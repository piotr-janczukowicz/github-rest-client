package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubDiffEntry;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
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
class GitHubPullRequestApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPullRequestApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPullRequestApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/pulls?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]"));

        final List<GitHubPullRequestSimple> items =
                call(api -> api.list("owner", "repo").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.pullRequestSimple(), CommonCatalogFixtures.pullRequestSimple());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPullRequest.class, "pull-request.json")));

        final GitHubPullRequest result =
                call(api -> api.create("owner", "repo", PullRequestsCatalogFixtures.createPullRequestPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequest());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.createPullRequestPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/pulls", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request =
                api -> api.create("owner", "repo", PullRequestsCatalogFixtures.createPullRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPullRequest.class, "pull-request.json")));

        final Optional<GitHubPullRequest> result = call(api -> api.get("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(PullRequestsCatalogFixtures.pullRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pulls/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPullRequest> result = call(api -> api.get("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000");
    }

    @Test
    void getDiff_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.getDiff("owner", "repo", 3_000_000_000L));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pulls/3000000000");
        HTTP.verifyHeader(GET, "/repos/owner/repo/pulls/3000000000", "Accept", "application/vnd.github.diff");
    }

    @Test
    void getDiff_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.getDiff("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000");
    }

    @Test
    void getPatch_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.getPatch("owner", "repo", 3_000_000_000L));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pulls/3000000000");
        HTTP.verifyHeader(GET, "/repos/owner/repo/pulls/3000000000", "Accept", "application/vnd.github.patch");
    }

    @Test
    void getPatch_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.getPatch("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/pulls/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPullRequest.class, "pull-request.json")));

        final GitHubPullRequest result = call(api ->
                api.update("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequest());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pulls/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/pulls/3000000000",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.updatePullRequestPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/pulls/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/pulls/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request = api ->
                api.update("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pulls/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/pulls/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPullRequest.class, "pull-request.json")));

        final GitHubPullRequest result = call(api -> api.update("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequest());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pulls/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/pulls/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/pulls/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request = api -> api.update("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pulls/3000000000");
    }

    @Test
    void listCommits_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/commits",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/pulls/3000000000/commits?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]"));

        final List<GitHubCommit> items =
                call(api -> api.listCommits("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.commit(), CommonCatalogFixtures.commit());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/commits", 2);
    }

    @Test
    void listFiles_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/files",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubDiffEntry.class, "diff-entry.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/pulls/3000000000/files?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubDiffEntry.class, "diff-entry.json") + "]"));

        final List<GitHubDiffEntry> items =
                call(api -> api.listFiles("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.diffEntry(), CommonCatalogFixtures.diffEntry());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/files", 2);
    }

    @Test
    void checkIfMerged_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000/merge", 200);

        final boolean exists = call(api -> api.checkIfMerged("owner", "repo", 3_000_000_000L));

        assertThat(exists).isTrue();
    }

    @Test
    void merge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/merge",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestMergeResult.class, "pull-request-merge-result.json")));

        final GitHubPullRequestMergeResult result = call(api ->
                api.merge("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestMergeResult());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/merge");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/pulls/3000000000/merge",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.mergePullRequestPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/pulls/3000000000/merge", "Content-Type", "application/json");
    }

    @Test
    void merge_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pulls/3000000000/merge", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request = api ->
                api.merge("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/merge");
    }

    @Test
    void mergeWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/merge",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestMergeResult.class, "pull-request-merge-result.json")));

        final GitHubPullRequestMergeResult result = call(api -> api.merge("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestMergeResult());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/merge");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/pulls/3000000000/merge");
    }

    @Test
    void mergeWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pulls/3000000000/merge", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request = api -> api.merge("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/merge");
    }

    @Test
    void mergeAsync_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/merge-async",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestMergeAsyncResult.class, "pull-request-merge-async-result.json")));

        final GitHubPullRequestMergeAsyncResult result = call(api -> api.mergeAsync(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestAsyncPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestMergeAsyncResult());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/merge-async");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/pulls/3000000000/merge-async",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.mergePullRequestAsyncPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/pulls/3000000000/merge-async", "Content-Type", "application/json");
    }

    @Test
    void mergeAsync_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pulls/3000000000/merge-async", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request = api -> api.mergeAsync(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestAsyncPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/merge-async");
    }

    @Test
    void mergeAsyncWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/merge-async",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestMergeAsyncResult.class, "pull-request-merge-async-result.json")));

        final GitHubPullRequestMergeAsyncResult result = call(api -> api.mergeAsync("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestMergeAsyncResult());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/merge-async");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/pulls/3000000000/merge-async");
    }

    @Test
    void mergeAsyncWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pulls/3000000000/merge-async", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request = api -> api.mergeAsync("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/merge-async");
    }

    @Test
    void getMergeAsyncResult_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/merge-async/uuid",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestMergeAsyncResult.class, "pull-request-merge-async-result.json")));

        final Optional<GitHubPullRequestMergeAsyncResult> result =
                call(api -> api.getMergeAsyncResult("owner", "repo", 3_000_000_000L, "uuid"));

        assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestMergeAsyncResult());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/merge-async/uuid");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pulls/3000000000/merge-async/uuid");
    }

    @Test
    void getMergeAsyncResult_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000/merge-async/uuid", GitHubApiStubSupport.notFound());

        final Optional<GitHubPullRequestMergeAsyncResult> result =
                call(api -> api.getMergeAsyncResult("owner", "repo", 3_000_000_000L, "uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/merge-async/uuid");
    }

    @Test
    void updateBranch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/update-branch",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestBranchUpdateResult.class, "pull-request-branch-update-result.json")));

        final GitHubPullRequestBranchUpdateResult result = call(api -> api.updateBranch(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestBranchPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestBranchUpdateResult());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/update-branch");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/pulls/3000000000/update-branch",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.updatePullRequestBranchPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/pulls/3000000000/update-branch", "Content-Type", "application/json");
    }

    @Test
    void updateBranch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pulls/3000000000/update-branch", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request = api -> api.updateBranch(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestBranchPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/update-branch");
    }

    @Test
    void updateBranchWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/update-branch",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestBranchUpdateResult.class, "pull-request-branch-update-result.json")));

        final GitHubPullRequestBranchUpdateResult result =
                call(api -> api.updateBranch("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestBranchUpdateResult());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/update-branch");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/pulls/3000000000/update-branch");
    }

    @Test
    void updateBranchWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pulls/3000000000/update-branch", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestApi, Object> request =
                api -> api.updateBranch("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/update-branch");
    }
}
