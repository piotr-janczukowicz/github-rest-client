package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubIssuesArtifactsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesArtifactsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesArtifactsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubIssuesArtifactsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubIssuesArtifactsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listIssueArtifacts_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/artifacts",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/artifacts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json") + "]"));

        final List<GitHubIssueArtifact> items = call(
                api -> api.listIssueArtifacts("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(IssuesCatalogFixtures.issueArtifact(), IssuesCatalogFixtures.issueArtifact());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/artifacts", 2);
    }

    @Test
    void createIssueArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/artifacts",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json")));

        final GitHubIssueArtifact result = call(api -> api.createIssueArtifact(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.createIssueArtifactPayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueArtifact());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/artifacts");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/artifacts",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.createIssueArtifactPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/issues/3000000000/artifacts", "Content-Type", "application/json");
    }

    @Test
    void createIssueArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/3000000000/artifacts", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesArtifactsApi, Object> request = api -> api.createIssueArtifact(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.createIssueArtifactPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/artifacts");
    }

    @Test
    void getIssueArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/artifacts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetIssueArtifactResponse.class, "issue-artifact.json")));

        final Optional<GitHubGetIssueArtifactResponse> result =
                call(api -> api.getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(IssuesCatalogFixtures.issueArtifact());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/artifacts/3000000000");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/issues/3000000000/artifacts/3000000000", "per_page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/issues/3000000000/artifacts/3000000000", "page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/issues/3000000000/artifacts/3000000000");
    }

    @Test
    void getIssueArtifact_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/issues/3000000000/artifacts/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetIssueArtifactResponse> result =
                call(api -> api.getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/artifacts/3000000000");
    }

    @Test
    void updateIssueArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/issues/3000000000/artifacts/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json")));

        final GitHubIssueArtifact result = call(api -> api.updateIssueArtifact(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, IssuesCatalogFixtures.updateIssueArtifactPayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueArtifact());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/3000000000/artifacts/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/issues/3000000000/artifacts/3000000000",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.updateIssueArtifactPayload()));
        HTTP.verifyHeader(
                PATCH, "/repos/owner/repo/issues/3000000000/artifacts/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateIssueArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/issues/3000000000/artifacts/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesArtifactsApi, Object> request = api -> api.updateIssueArtifact(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, IssuesCatalogFixtures.updateIssueArtifactPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/3000000000/artifacts/3000000000");
    }

    @Test
    void deleteIssueArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/artifacts/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/artifacts/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/artifacts/3000000000");
    }

    @Test
    void deleteIssueArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/artifacts/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssuesArtifactsApi> request =
                api -> api.deleteIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/artifacts/3000000000");
    }
}
