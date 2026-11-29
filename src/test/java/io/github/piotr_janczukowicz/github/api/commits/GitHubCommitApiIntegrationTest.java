package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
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
class GitHubCommitApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCommitApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCommitApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listCommits_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/commits?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]"));

        final List<GitHubCommit> items =
                call(api -> api.listCommits("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.commit(), CommonCatalogFixtures.commit());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits", 2);
    }

    @Test
    void listBranchesForHeadCommit_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits/commit_sha/branches-where-head",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubBranchShort.class, "branch-short.json") + "]"));

        final List<GitHubBranchShort> result =
                call(api -> api.listBranchesForHeadCommit("owner", "repo", "commit_sha"));

        assertThat(result).containsExactly(CommitsCatalogFixtures.branchShort());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/commit_sha/branches-where-head");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/commits/commit_sha/branches-where-head");
    }

    @Test
    void listPullRequestsAssociatedWithCommit_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits/commit_sha/pulls",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/commits/commit_sha/pulls?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]"));

        final List<GitHubPullRequestSimple> items =
                call(api -> api.listPullRequestsAssociatedWithCommit("owner", "repo", "commit_sha")
                        .all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.pullRequestSimple(), CommonCatalogFixtures.pullRequestSimple());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/commit_sha/pulls", 2);
    }

    @Test
    void getCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits/ref",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCommit.class, "commit.json")));

        final Optional<GitHubCommit> result = call(api -> api.getCommit("owner", "repo", "ref"));

        assertThat(result).contains(CommonCatalogFixtures.commit());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/commits/ref");
    }

    @Test
    void getCommit_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/commits/ref", GitHubApiStubSupport.notFound());

        final Optional<GitHubCommit> result = call(api -> api.getCommit("owner", "repo", "ref"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref");
    }

    @Test
    void getCommitDiff_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/commits/ref", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.getCommitDiff("owner", "repo", "ref"));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/commits/ref");
        HTTP.verifyHeader(GET, "/repos/owner/repo/commits/ref", "Accept", "application/vnd.github.diff");
    }

    @Test
    void getCommitDiff_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/commits/ref", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.getCommitDiff("owner", "repo", "ref"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref");
    }

    @Test
    void getCommitPatch_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/commits/ref", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.getCommitPatch("owner", "repo", "ref"));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/commits/ref");
        HTTP.verifyHeader(GET, "/repos/owner/repo/commits/ref", "Accept", "application/vnd.github.patch");
    }

    @Test
    void getCommitPatch_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/commits/ref", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.getCommitPatch("owner", "repo", "ref"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref");
    }

    @Test
    void getCommitSha_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/commits/ref", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.getCommitSha("owner", "repo", "ref"));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/commits/ref", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/commits/ref");
        HTTP.verifyHeader(GET, "/repos/owner/repo/commits/ref", "Accept", "application/vnd.github.sha");
    }

    @Test
    void getCommitSha_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/commits/ref", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.getCommitSha("owner", "repo", "ref"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref");
    }

    @Test
    void compareCommits_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/compare/basehead",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCommitComparison.class, "commit-comparison.json")));

        final Optional<GitHubCommitComparison> result = call(api -> api.compareCommits("owner", "repo", "basehead"));

        assertThat(result).contains(CommitsCatalogFixtures.commitComparison());
        HTTP.verifyRequested(GET, "/repos/owner/repo/compare/basehead");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/compare/basehead", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/compare/basehead", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/compare/basehead");
    }

    @Test
    void compareCommits_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/compare/basehead", GitHubApiStubSupport.notFound());

        final Optional<GitHubCommitComparison> result = call(api -> api.compareCommits("owner", "repo", "basehead"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/compare/basehead");
    }

    @Test
    void compareCommitsDiff_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/compare/basehead", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.compareCommitsDiff("owner", "repo", "basehead"));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/compare/basehead");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/compare/basehead", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/compare/basehead", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/compare/basehead");
        HTTP.verifyHeader(GET, "/repos/owner/repo/compare/basehead", "Accept", "application/vnd.github.diff");
    }

    @Test
    void compareCommitsDiff_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/compare/basehead", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.compareCommitsDiff("owner", "repo", "basehead"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/compare/basehead");
    }

    @Test
    void compareCommitsPatch_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/compare/basehead", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.compareCommitsPatch("owner", "repo", "basehead"));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/compare/basehead");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/compare/basehead", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/compare/basehead", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/compare/basehead");
        HTTP.verifyHeader(GET, "/repos/owner/repo/compare/basehead", "Accept", "application/vnd.github.patch");
    }

    @Test
    void compareCommitsPatch_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/compare/basehead", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.compareCommitsPatch("owner", "repo", "basehead"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/compare/basehead");
    }
}
