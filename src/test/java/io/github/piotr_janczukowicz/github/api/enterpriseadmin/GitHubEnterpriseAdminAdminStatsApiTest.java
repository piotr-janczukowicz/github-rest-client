package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseAdminAdminStatsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminAdminStatsApi api() {
        return new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminAdminStatsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getServerStatistics_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getServerStatistics("enterprise_or_org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getServerStatistics_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getServerStatistics("enterprise_or_org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getServerStatistics_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubServerStatistics.class, "server-statistics.json") + "]"));

        final List<GitHubServerStatistics> result = api().getServerStatistics("enterprise_or_org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.serverStatistics());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprise-installation/enterprise_or_org/server-statistics");
        });
    }

    @Test
    void getServerStatistics_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getServerStatistics("enterprise_or_org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getServerStatistics_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getServerStatistics(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterpriseOrOrg");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getAllStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAllStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getAllStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAllStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubEnterpriseOverview.class, "enterprise-overview.json")));

        final GitHubEnterpriseOverview result = api().getAllStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/all");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAllStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAllStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getCommentStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getCommentStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCommentStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getCommentStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCommentStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseCommentOverview.class, "enterprise-comment-overview.json")));

        final GitHubEnterpriseCommentOverview result = api().getCommentStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseCommentOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/comments");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCommentStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getCommentStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getGistStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getGistStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGistStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getGistStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGistStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubEnterpriseGistOverview.class, "enterprise-gist-overview.json")));

        final GitHubEnterpriseGistOverview result = api().getGistStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseGistOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/gists");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGistStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGistStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getHooksStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getHooksStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHooksStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getHooksStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHooksStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubEnterpriseHookOverview.class, "enterprise-hook-overview.json")));

        final GitHubEnterpriseHookOverview result = api().getHooksStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseHookOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/hooks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHooksStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHooksStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getIssueStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getIssueStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getIssueStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getIssueStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getIssueStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubEnterpriseIssueOverview.class, "enterprise-issue-overview.json")));

        final GitHubEnterpriseIssueOverview result = api().getIssueStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseIssueOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/issues");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssueStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getIssueStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getMilestoneStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getMilestoneStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getMilestoneStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getMilestoneStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getMilestoneStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseMilestoneOverview.class, "enterprise-milestone-overview.json")));

        final GitHubEnterpriseMilestoneOverview result = api().getMilestoneStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseMilestoneOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/milestones");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMilestoneStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getMilestoneStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getOrgStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getOrgStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrgStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getOrgStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrgStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseOrganizationOverview.class, "enterprise-organization-overview.json")));

        final GitHubEnterpriseOrganizationOverview result = api().getOrgStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseOrganizationOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/orgs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrgStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getPagesStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getPagesStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPagesStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getPagesStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPagesStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubEnterprisePageOverview.class, "enterprise-page-overview.json")));

        final GitHubEnterprisePageOverview result = api().getPagesStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterprisePageOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/pages");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPagesStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getPagesStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getPullRequestStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getPullRequestStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPullRequestStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getPullRequestStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPullRequestStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterprisePullRequestOverview.class, "enterprise-pull-request-overview.json")));

        final GitHubEnterprisePullRequestOverview result = api().getPullRequestStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterprisePullRequestOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/pulls");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequestStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getPullRequestStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getRepoStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getRepoStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepoStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getRepoStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepoStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseRepositoryOverview.class, "enterprise-repository-overview.json")));

        final GitHubEnterpriseRepositoryOverview result = api().getRepoStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseRepositoryOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepoStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getRepoStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getSecurityProducts_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getSecurityProducts);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSecurityProducts_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getSecurityProducts);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSecurityProducts_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseSecurityProductsOverview.class,
                                "enterprise-security-products-overview.json")));

        final GitHubEnterpriseSecurityProductsOverview result = api().getSecurityProducts();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseSecurityProductsOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/security-products");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSecurityProducts_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getSecurityProducts());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getUserStats_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getUserStats);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getUserStats_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAdminStatsApi otherFlavor =
                new GitHubEnterpriseAdminAdminStatsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::getUserStats);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getUserStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubEnterpriseUserOverview.class, "enterprise-user-overview.json")));

        final GitHubEnterpriseUserOverview result = api().getUserStats();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseUserOverview());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/stats/users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUserStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getUserStats());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }
}
