package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubPullRequestsStacksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPullRequestsStacksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPullRequestsStacksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/stacks",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubPullRequestStackMinimal.class, "pull-request-stack-minimal.json")
                                + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/stacks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubPullRequestStackMinimal.class, "pull-request-stack-minimal.json")
                        + "]"));

        final List<GitHubPullRequestStackMinimal> items =
                call(api -> api.list("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        PullRequestsCatalogFixtures.pullRequestStackMinimal(),
                        PullRequestsCatalogFixtures.pullRequestStackMinimal());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stacks", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/stacks",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestStackDetail.class, "pull-request-stack-detail.json")));

        final GitHubPullRequestStackDetail result =
                call(api -> api.create("owner", "repo", PullRequestsCatalogFixtures.createPullRequestStackPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestStackDetail());
        HTTP.verifyRequested(POST, "/repos/owner/repo/stacks");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/stacks",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.createPullRequestStackPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/stacks", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/stacks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsStacksApi, Object> request =
                api -> api.create("owner", "repo", PullRequestsCatalogFixtures.createPullRequestStackPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/stacks");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/stacks/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestStackDetail.class, "pull-request-stack-detail.json")));

        final Optional<GitHubPullRequestStackDetail> result = call(api -> api.get("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestStackDetail());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stacks/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stacks/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stacks/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPullRequestStackDetail> result = call(api -> api.get("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/stacks/3000000000");
    }

    @Test
    void add_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/stacks/3000000000/add",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestStackDetail.class, "pull-request-stack-detail.json")));

        final GitHubPullRequestStackDetail result = call(api ->
                api.add("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.addPullRequestsToStackPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestStackDetail());
        HTTP.verifyRequested(POST, "/repos/owner/repo/stacks/3000000000/add");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/stacks/3000000000/add",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.addPullRequestsToStackPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/stacks/3000000000/add", "Content-Type", "application/json");
    }

    @Test
    void add_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/stacks/3000000000/add", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsStacksApi, Object> request = api ->
                api.add("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.addPullRequestsToStackPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/stacks/3000000000/add");
    }

    @Test
    void unstack_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/stacks/3000000000/unstack",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestStackDetail.class, "pull-request-stack-detail.json")));

        final Optional<GitHubPullRequestStackDetail> result = call(api -> api.unstack("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestStackDetail());
        HTTP.verifyRequested(POST, "/repos/owner/repo/stacks/3000000000/unstack");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/stacks/3000000000/unstack");
    }

    @Test
    void unstack_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/stacks/3000000000/unstack", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsStacksApi, Object> request =
                api -> api.unstack("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/stacks/3000000000/unstack");
    }

    @Test
    void unstack_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/stacks/3000000000/unstack", GitHubApiStubSupport.noContent());

        final Optional<GitHubPullRequestStackDetail> result = call(api -> api.unstack("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(POST, "/repos/owner/repo/stacks/3000000000/unstack");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/stacks/3000000000/unstack");
    }
}
