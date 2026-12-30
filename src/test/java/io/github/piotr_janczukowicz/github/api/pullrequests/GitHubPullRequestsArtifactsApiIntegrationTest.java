package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
class GitHubPullRequestsArtifactsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPullRequestsArtifactsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPullRequestsArtifactsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubPullRequestsArtifactsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubPullRequestsArtifactsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPullRequestArtifacts_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/artifacts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/pulls/3000000000/artifacts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json") + "]"));

        final List<GitHubPullRequestArtifact> items = call(api ->
                api.listPullRequestArtifacts("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        PullRequestsCatalogFixtures.pullRequestArtifact(),
                        PullRequestsCatalogFixtures.pullRequestArtifact());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/artifacts", 2);
    }

    @Test
    void getPullRequestArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/artifacts/identifier",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetPullRequestArtifactResponse.class, "get-pull-request-artifact-response.json")));

        final Optional<GitHubGetPullRequestArtifactResponse> result =
                call(api -> api.getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier"));

        assertThat(result).contains(PullRequestsCatalogFixtures.getPullRequestArtifactResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
    }

    @Test
    void getPullRequestArtifact_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetPullRequestArtifactResponse> result =
                call(api -> api.getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
    }

    @Test
    void createOrUpdatePullRequestArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/artifacts/identifier",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")));

        final GitHubPullRequestArtifact result = call(api -> api.createOrUpdatePullRequestArtifact(
                "owner",
                "repo",
                3_000_000_000L,
                "identifier",
                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestArtifact());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/pulls/3000000000/artifacts/identifier",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload()));
        HTTP.verifyHeader(
                PUT, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdatePullRequestArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsArtifactsApi, Object> request = api -> api.createOrUpdatePullRequestArtifact(
                "owner",
                "repo",
                3_000_000_000L,
                "identifier",
                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
    }

    @Test
    void updatePullRequestArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/pulls/3000000000/artifacts/identifier",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")));

        final GitHubPullRequestArtifact result = call(api -> api.updatePullRequestArtifact(
                "owner",
                "repo",
                3_000_000_000L,
                "identifier",
                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestArtifact());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/pulls/3000000000/artifacts/identifier",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.updatePullRequestArtifactPayload()));
        HTTP.verifyHeader(
                PATCH, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", "Content-Type", "application/json");
    }

    @Test
    void updatePullRequestArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsArtifactsApi, Object> request = api -> api.updatePullRequestArtifact(
                "owner",
                "repo",
                3_000_000_000L,
                "identifier",
                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
    }

    @Test
    void deletePullRequestArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", GitHubApiStubSupport.noContent());

        run(api -> api.deletePullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
    }

    @Test
    void deletePullRequestArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/pulls/3000000000/artifacts/identifier", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPullRequestsArtifactsApi> request =
                api -> api.deletePullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/3000000000/artifacts/identifier");
    }
}
