package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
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
class GitHubBranchApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubBranchApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubBranchApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listBranches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubShortBranch.class, "short-branch.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/branches?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubShortBranch.class, "short-branch.json") + "]"));

        final List<GitHubShortBranch> items =
                call(api -> api.listBranches("owner", "repo").all());

        assertThat(items).containsExactly(BranchesCatalogFixtures.shortBranch(), BranchesCatalogFixtures.shortBranch());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches", 2);
    }

    @Test
    void getBranch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubBranchWithProtection.class, "branch-with-protection.json")));

        final Optional<GitHubBranchWithProtection> result = call(api -> api.getBranch("owner", "repo", "branch"));

        assertThat(result).contains(BranchesCatalogFixtures.branchWithProtection());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch");
    }

    @Test
    void getBranch_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/branches/branch", GitHubApiStubSupport.notFound());

        final Optional<GitHubBranchWithProtection> result = call(api -> api.getBranch("owner", "repo", "branch"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch");
    }

    @Test
    void renameBranch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/rename",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubBranchWithProtection.class, "branch-with-protection.json")));

        final GitHubBranchWithProtection result =
                call(api -> api.renameBranch("owner", "repo", "branch", BranchesCatalogFixtures.renameBranchPayload()));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.branchWithProtection());
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/rename");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/branches/branch/rename",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.renameBranchPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/branches/branch/rename", "Content-Type", "application/json");
    }

    @Test
    void renameBranch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/branches/branch/rename", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchApi, Object> request =
                api -> api.renameBranch("owner", "repo", "branch", BranchesCatalogFixtures.renameBranchPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/rename");
    }

    @Test
    void mergeUpstream_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/merge-upstream",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubMergedUpstream.class, "merged-upstream.json")));

        final GitHubMergedUpstream result =
                call(api -> api.mergeUpstream("owner", "repo", BranchesCatalogFixtures.mergeUpstreamPayload()));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.mergedUpstream());
        HTTP.verifyRequested(POST, "/repos/owner/repo/merge-upstream");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/merge-upstream",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.mergeUpstreamPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/merge-upstream", "Content-Type", "application/json");
    }

    @Test
    void mergeUpstream_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/merge-upstream", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchApi, Object> request =
                api -> api.mergeUpstream("owner", "repo", BranchesCatalogFixtures.mergeUpstreamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/merge-upstream");
    }

    @Test
    void merge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/merges",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCommit.class, "commit.json")));

        final Optional<GitHubCommit> result =
                call(api -> api.merge("owner", "repo", BranchesCatalogFixtures.mergeBranchPayload()));

        assertThat(result).contains(CommonCatalogFixtures.commit());
        HTTP.verifyRequested(POST, "/repos/owner/repo/merges");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/merges",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.mergeBranchPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/merges", "Content-Type", "application/json");
    }

    @Test
    void merge_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/merges", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchApi, Object> request =
                api -> api.merge("owner", "repo", BranchesCatalogFixtures.mergeBranchPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/merges");
    }

    @Test
    void merge_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/merges", GitHubApiStubSupport.noContent());

        final Optional<GitHubCommit> result =
                call(api -> api.merge("owner", "repo", BranchesCatalogFixtures.mergeBranchPayload()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(POST, "/repos/owner/repo/merges");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/merges",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.mergeBranchPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/merges", "Content-Type", "application/json");
    }
}
