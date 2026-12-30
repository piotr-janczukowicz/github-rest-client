package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsArtifactsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsArtifactsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsArtifactsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsArtifactsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsArtifactsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listArtifactsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/artifacts",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubArtifacts.class, "artifacts.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/actions/artifacts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubArtifacts.class, "artifacts.json")));

        final List<GitHubArtifact> items =
                call(api -> api.listArtifactsForRepo("owner", "repo").all());

        final List<GitHubArtifact> once = ActionsCatalogFixtures.artifacts().artifacts();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/artifacts", 2);
    }

    @Test
    void getArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/artifacts/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubArtifact.class, "artifact.json")));

        final Optional<GitHubArtifact> result = call(api -> api.getArtifact("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.artifact());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/artifacts/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/artifacts/3000000000");
    }

    @Test
    void getArtifact_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/artifacts/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubArtifact> result = call(api -> api.getArtifact("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/artifacts/3000000000");
    }

    @Test
    void deleteArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/artifacts/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteArtifact("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/artifacts/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/artifacts/3000000000");
    }

    @Test
    void deleteArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/artifacts/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsArtifactsApi> request =
                api -> api.deleteArtifact("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/artifacts/3000000000");
    }

    @Test
    void downloadArtifact_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/actions/artifacts/3000000000/zip", "https://github.example.test/files/1", 302);

        final URI location = call(
                api -> api.downloadArtifact("owner", "repo", 3_000_000_000L, GitHubDownloadArtifactArchiveFormat.ZIP));

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadArtifact_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/actions/artifacts/3000000000/zip",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadArtifact("owner", "repo", 3_000_000_000L, GitHubDownloadArtifactArchiveFormat.ZIP, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void listWorkflowRunArtifacts_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000/artifacts",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubArtifacts.class, "artifacts.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/actions/runs/3000000000/artifacts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubArtifacts.class, "artifacts.json")));

        final List<GitHubArtifact> items = call(api ->
                api.listWorkflowRunArtifacts("owner", "repo", 3_000_000_000L).all());

        final List<GitHubArtifact> once = ActionsCatalogFixtures.artifacts().artifacts();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/artifacts", 2);
    }
}
