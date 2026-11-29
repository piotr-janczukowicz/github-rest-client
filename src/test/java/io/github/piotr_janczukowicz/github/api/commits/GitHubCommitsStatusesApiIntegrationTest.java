package io.github.piotr_janczukowicz.github.api.commits;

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
class GitHubCommitsStatusesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCommitsStatusesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCommitsStatusesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getCombinedStatusForRef_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits/ref/status",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCombinedCommitStatus.class, "combined-commit-status.json")));

        final Optional<GitHubCombinedCommitStatus> result =
                call(api -> api.getCombinedStatusForRef("owner", "repo", "ref"));

        assertThat(result).contains(CommitsCatalogFixtures.combinedCommitStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref/status");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref/status", "per_page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref/status", "page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/commits/ref/status");
    }

    @Test
    void getCombinedStatusForRef_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/commits/ref/status", GitHubApiStubSupport.notFound());

        final Optional<GitHubCombinedCommitStatus> result =
                call(api -> api.getCombinedStatusForRef("owner", "repo", "ref"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref/status");
    }

    @Test
    void listCommitStatusesForRef_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits/ref/statuses",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubCommitStatus.class, "commit-status.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/commits/ref/statuses?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCommitStatus.class, "commit-status.json") + "]"));

        final List<GitHubCommitStatus> items =
                call(api -> api.listCommitStatusesForRef("owner", "repo", "ref").all());

        assertThat(items).containsExactly(CommitsCatalogFixtures.commitStatus(), CommitsCatalogFixtures.commitStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref/statuses", 2);
    }

    @Test
    void createCommitStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/statuses/sha",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCommitStatus.class, "commit-status.json")));

        final GitHubCommitStatus result = call(api ->
                api.createCommitStatus("owner", "repo", "sha", CommitsCatalogFixtures.createCommitStatusPayload()));

        assertThat(result).isEqualTo(CommitsCatalogFixtures.commitStatus());
        HTTP.verifyRequested(POST, "/repos/owner/repo/statuses/sha");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/statuses/sha",
                GitHubApiStubSupport.json(CommitsCatalogFixtures.createCommitStatusPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/statuses/sha", "Content-Type", "application/json");
    }

    @Test
    void createCommitStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/statuses/sha", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCommitsStatusesApi, Object> request = api ->
                api.createCommitStatus("owner", "repo", "sha", CommitsCatalogFixtures.createCommitStatusPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/statuses/sha");
    }
}
