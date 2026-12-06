package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubEnterpriseAdminStatsApi extends GitHubResourceApi {
    private static final PathTemplate GET_SERVER_STATISTICS =
            PathTemplate.of("/enterprise-installation/{enterprise_or_org}/server-statistics");
    private static final PathTemplate GET_ALL_STATS = PathTemplate.of("/enterprise/stats/all");
    private static final PathTemplate GET_COMMENT_STATS = PathTemplate.of("/enterprise/stats/comments");
    private static final PathTemplate GET_GIST_STATS = PathTemplate.of("/enterprise/stats/gists");
    private static final PathTemplate GET_HOOKS_STATS = PathTemplate.of("/enterprise/stats/hooks");
    private static final PathTemplate GET_ISSUE_STATS = PathTemplate.of("/enterprise/stats/issues");
    private static final PathTemplate GET_MILESTONE_STATS = PathTemplate.of("/enterprise/stats/milestones");
    private static final PathTemplate GET_ORG_STATS = PathTemplate.of("/enterprise/stats/orgs");
    private static final PathTemplate GET_PAGES_STATS = PathTemplate.of("/enterprise/stats/pages");
    private static final PathTemplate GET_PULL_REQUEST_STATS = PathTemplate.of("/enterprise/stats/pulls");
    private static final PathTemplate GET_REPO_STATS = PathTemplate.of("/enterprise/stats/repos");
    private static final PathTemplate GET_SECURITY_PRODUCTS = PathTemplate.of("/enterprise/stats/security-products");
    private static final PathTemplate GET_USER_STATS = PathTemplate.of("/enterprise/stats/users");
    private static final JsonType<List<GitHubServerStatistics>> SERVER_STATISTICS_LIST_TYPE =
            JsonTypes.listOf(GitHubServerStatistics.class);

    public GitHubEnterpriseAdminStatsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get server statistics ({@code GET /enterprise-installation/{enterprise_or_org}/server-statistics}).
     *
     * @param enterpriseOrOrg the enterprise or org
     * @return the items
     * @throws IllegalArgumentException if {@code enterpriseOrOrg} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public List<GitHubServerStatistics> getServerStatistics(final String enterpriseOrOrg) throws IOException {
        return getServerStatistics(enterpriseOrOrg, GitHubGetServerStatisticsFilter.empty());
    }

    /**
     * Get server statistics ({@code GET /enterprise-installation/{enterprise_or_org}/server-statistics}).
     *
     * @param enterpriseOrOrg the enterprise or org
     * @param filter the optional query parameters
     * @return the items
     * @throws IllegalArgumentException if {@code enterpriseOrOrg} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public List<GitHubServerStatistics> getServerStatistics(
            final String enterpriseOrOrg, final GitHubGetServerStatisticsFilter filter) throws IOException {
        requireFlavor("enterprise-admin/get-server-statistics", GitHubFlavor.GHEC);
        requireNotBlank(enterpriseOrOrg, "enterpriseOrOrg");
        requireNonNull(filter, "filter");
        return caller.fetch(
                get(GET_SERVER_STATISTICS, enterpriseOrOrg).withQuery(filter.toQueryParameters()),
                SERVER_STATISTICS_LIST_TYPE);
    }

    /**
     * Get all stats ({@code GET /enterprise/stats/all}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseOverview getAllStats() throws IOException {
        requireFlavor("enterprise-admin/get-all-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_ALL_STATS), GitHubEnterpriseOverview.class);
    }

    /**
     * Get comment stats ({@code GET /enterprise/stats/comments}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseCommentOverview getCommentStats() throws IOException {
        requireFlavor("enterprise-admin/get-comment-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_COMMENT_STATS), GitHubEnterpriseCommentOverview.class);
    }

    /**
     * Get gist stats ({@code GET /enterprise/stats/gists}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseGistOverview getGistStats() throws IOException {
        requireFlavor("enterprise-admin/get-gist-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_GIST_STATS), GitHubEnterpriseGistOverview.class);
    }

    /**
     * Get hooks stats ({@code GET /enterprise/stats/hooks}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseHookOverview getHooksStats() throws IOException {
        requireFlavor("enterprise-admin/get-hooks-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_HOOKS_STATS), GitHubEnterpriseHookOverview.class);
    }

    /**
     * Get issue stats ({@code GET /enterprise/stats/issues}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseIssueOverview getIssueStats() throws IOException {
        requireFlavor("enterprise-admin/get-issue-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_ISSUE_STATS), GitHubEnterpriseIssueOverview.class);
    }

    /**
     * Get milestone stats ({@code GET /enterprise/stats/milestones}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseMilestoneOverview getMilestoneStats() throws IOException {
        requireFlavor("enterprise-admin/get-milestone-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_MILESTONE_STATS), GitHubEnterpriseMilestoneOverview.class);
    }

    /**
     * Get org stats ({@code GET /enterprise/stats/orgs}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseOrganizationOverview getOrgStats() throws IOException {
        requireFlavor("enterprise-admin/get-org-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_ORG_STATS), GitHubEnterpriseOrganizationOverview.class);
    }

    /**
     * Get pages stats ({@code GET /enterprise/stats/pages}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterprisePageOverview getPagesStats() throws IOException {
        requireFlavor("enterprise-admin/get-pages-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_PAGES_STATS), GitHubEnterprisePageOverview.class);
    }

    /**
     * Get pull request stats ({@code GET /enterprise/stats/pulls}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterprisePullRequestOverview getPullRequestStats() throws IOException {
        requireFlavor("enterprise-admin/get-pull-request-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_PULL_REQUEST_STATS), GitHubEnterprisePullRequestOverview.class);
    }

    /**
     * Get repo stats ({@code GET /enterprise/stats/repos}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseRepositoryOverview getRepoStats() throws IOException {
        requireFlavor("enterprise-admin/get-repo-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_REPO_STATS), GitHubEnterpriseRepositoryOverview.class);
    }

    /**
     * Get security products ({@code GET /enterprise/stats/security-products}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseSecurityProductsOverview getSecurityProducts() throws IOException {
        requireFlavor("enterprise-admin/get-security-products", GitHubFlavor.GHES);
        return caller.fetch(get(GET_SECURITY_PRODUCTS), GitHubEnterpriseSecurityProductsOverview.class);
    }

    /**
     * Get user stats ({@code GET /enterprise/stats/users}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubEnterpriseUserOverview getUserStats() throws IOException {
        requireFlavor("enterprise-admin/get-user-stats", GitHubFlavor.GHES);
        return caller.fetch(get(GET_USER_STATS), GitHubEnterpriseUserOverview.class);
    }
}
