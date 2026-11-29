package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminAdminStatsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminAdminStatsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminAdminStatsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getServerStatistics_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise-installation/enterprise_or_org/server-statistics",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubServerStatistics.class, "server-statistics.json") + "]"));

        final List<GitHubServerStatistics> result = call(api -> api.getServerStatistics("enterprise_or_org"));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.serverStatistics());
        HTTP.verifyRequested(GET, "/enterprise-installation/enterprise_or_org/server-statistics");
        HTTP.verifyNoQueryParam(GET, "/enterprise-installation/enterprise_or_org/server-statistics", "date_start");
        HTTP.verifyNoQueryParam(GET, "/enterprise-installation/enterprise_or_org/server-statistics", "date_end");
        HTTP.verifyAbsentBody(GET, "/enterprise-installation/enterprise_or_org/server-statistics");
    }

    @Test
    void getAllStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/all",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubEnterpriseOverview.class, "enterprise-overview.json")));

        final GitHubEnterpriseOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getAllStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/all");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/all");
    }

    @Test
    void getAllStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/all", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getAllStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/all");
    }

    @Test
    void getCommentStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/comments",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseCommentOverview.class, "enterprise-comment-overview.json")));

        final GitHubEnterpriseCommentOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getCommentStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseCommentOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/comments");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/comments");
    }

    @Test
    void getCommentStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/comments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getCommentStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/comments");
    }

    @Test
    void getGistStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/gists",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubEnterpriseGistOverview.class, "enterprise-gist-overview.json")));

        final GitHubEnterpriseGistOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getGistStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseGistOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/gists");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/gists");
    }

    @Test
    void getGistStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/gists", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getGistStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/gists");
    }

    @Test
    void getHooksStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/hooks",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubEnterpriseHookOverview.class, "enterprise-hook-overview.json")));

        final GitHubEnterpriseHookOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getHooksStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseHookOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/hooks");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/hooks");
    }

    @Test
    void getHooksStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/hooks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getHooksStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/hooks");
    }

    @Test
    void getIssueStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/issues",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubEnterpriseIssueOverview.class, "enterprise-issue-overview.json")));

        final GitHubEnterpriseIssueOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getIssueStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseIssueOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/issues");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/issues");
    }

    @Test
    void getIssueStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/issues", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getIssueStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/issues");
    }

    @Test
    void getMilestoneStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/milestones",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseMilestoneOverview.class, "enterprise-milestone-overview.json")));

        final GitHubEnterpriseMilestoneOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getMilestoneStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseMilestoneOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/milestones");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/milestones");
    }

    @Test
    void getMilestoneStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/milestones", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getMilestoneStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/milestones");
    }

    @Test
    void getOrgStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/orgs",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseOrganizationOverview.class, "enterprise-organization-overview.json")));

        final GitHubEnterpriseOrganizationOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getOrgStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseOrganizationOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/orgs");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/orgs");
    }

    @Test
    void getOrgStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/orgs", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getOrgStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/orgs");
    }

    @Test
    void getPagesStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/pages",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubEnterprisePageOverview.class, "enterprise-page-overview.json")));

        final GitHubEnterprisePageOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getPagesStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterprisePageOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/pages");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/pages");
    }

    @Test
    void getPagesStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/pages", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getPagesStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/pages");
    }

    @Test
    void getPullRequestStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/pulls",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterprisePullRequestOverview.class, "enterprise-pull-request-overview.json")));

        final GitHubEnterprisePullRequestOverview result =
                call(GitHubEnterpriseAdminAdminStatsApi::getPullRequestStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterprisePullRequestOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/pulls");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/pulls");
    }

    @Test
    void getPullRequestStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/pulls", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getPullRequestStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/pulls");
    }

    @Test
    void getRepoStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/repos",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseRepositoryOverview.class, "enterprise-repository-overview.json")));

        final GitHubEnterpriseRepositoryOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getRepoStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseRepositoryOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/repos");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/repos");
    }

    @Test
    void getRepoStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/repos", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getRepoStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/repos");
    }

    @Test
    void getSecurityProducts_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/security-products",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseSecurityProductsOverview.class, "enterprise-security-products-overview.json")));

        final GitHubEnterpriseSecurityProductsOverview result =
                call(GitHubEnterpriseAdminAdminStatsApi::getSecurityProducts);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseSecurityProductsOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/security-products");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/security-products");
    }

    @Test
    void getSecurityProducts_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/security-products", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getSecurityProducts;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/security-products");
    }

    @Test
    void getUserStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/stats/users",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubEnterpriseUserOverview.class, "enterprise-user-overview.json")));

        final GitHubEnterpriseUserOverview result = call(GitHubEnterpriseAdminAdminStatsApi::getUserStats);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseUserOverview());
        HTTP.verifyRequested(GET, "/enterprise/stats/users");
        HTTP.verifyAbsentBody(GET, "/enterprise/stats/users");
    }

    @Test
    void getUserStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/stats/users", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAdminStatsApi, Object> request =
                GitHubEnterpriseAdminAdminStatsApi::getUserStats;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/stats/users");
    }
}
