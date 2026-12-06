package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubBillingUsageApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate GET_GITHUB_BILLING_AI_CREDIT_USAGE_REPOR =
            PathTemplate.of("/organizations/{org}/settings/billing/ai_credit/usage");
    private static final PathTemplate GET_GITHUB_BILLING_PREMIUM_REQUEST_USAGE =
            PathTemplate.of("/organizations/{org}/settings/billing/premium_request/usage");
    private static final PathTemplate GET_GITHUB_BILLING_USAGE_REPORT_ORG =
            PathTemplate.of("/organizations/{org}/settings/billing/usage");
    private static final PathTemplate GET_GITHUB_BILLING_USAGE_SUMMARY_REPORT =
            PathTemplate.of("/organizations/{org}/settings/billing/usage/summary");
    private static final PathTemplate GET_GITHUB_BILLING_AI_CREDIT_USAGE_REP_2 =
            PathTemplate.of("/users/{username}/settings/billing/ai_credit/usage");
    private static final PathTemplate GET_GITHUB_BILLING_PREMIUM_REQUEST_USA_2 =
            PathTemplate.of("/users/{username}/settings/billing/premium_request/usage");
    private static final PathTemplate GET_GITHUB_BILLING_USAGE_REPORT_USER =
            PathTemplate.of("/users/{username}/settings/billing/usage");
    private static final PathTemplate GET_GITHUB_BILLING_USAGE_SUMMARY_REPOR_2 =
            PathTemplate.of("/users/{username}/settings/billing/usage/summary");
    private static final PathTemplate GET_GITHUB_BILLING_AI_CREDIT_USAGE_REP_3 =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/ai_credit/usage");
    private static final PathTemplate GET_GITHUB_BILLING_PREMIUM_REQUEST_USA_3 =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/premium_request/usage");
    private static final PathTemplate GET_GITHUB_BILLING_USAGE_REPORT_GHE =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/usage");
    private static final PathTemplate GET_GITHUB_BILLING_USAGE_SUMMARY_REPOR_3 =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/usage/summary");

    public GitHubBillingUsageApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get github billing ai credit usage report org ({@code GET
     * /organizations/{org}/settings/billing/ai_credit/usage}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingAiCreditUsageReportOrg getGithubBillingAiCreditUsageReportOrg(final String org)
            throws IOException {
        return getGithubBillingAiCreditUsageReportOrg(org, GitHubGetGithubBillingAiCreditUsageReportOrgFilter.empty());
    }

    /**
     * Get github billing ai credit usage report org ({@code GET
     * /organizations/{org}/settings/billing/ai_credit/usage}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingAiCreditUsageReportOrg getGithubBillingAiCreditUsageReportOrg(
            final String org, final GitHubGetGithubBillingAiCreditUsageReportOrgFilter filter) throws IOException {
        requireFlavor("billing/get-github-billing-ai-credit-usage-report-org", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_AI_CREDIT_USAGE_REPOR, org).withQuery(filter.toQueryParameters()),
                GitHubBillingAiCreditUsageReportOrg.class);
    }

    /**
     * Get github billing premium request usage report org ({@code GET
     * /organizations/{org}/settings/billing/premium_request/usage}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingPremiumRequestUsageReportOrg getGithubBillingPremiumRequestUsageReportOrg(final String org)
            throws IOException {
        return getGithubBillingPremiumRequestUsageReportOrg(
                org, GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter.empty());
    }

    /**
     * Get github billing premium request usage report org ({@code GET
     * /organizations/{org}/settings/billing/premium_request/usage}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingPremiumRequestUsageReportOrg getGithubBillingPremiumRequestUsageReportOrg(
            final String org, final GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter filter)
            throws IOException {
        requireFlavor("billing/get-github-billing-premium-request-usage-report-org", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_PREMIUM_REQUEST_USAGE, org).withQuery(filter.toQueryParameters()),
                GitHubBillingPremiumRequestUsageReportOrg.class);
    }

    /**
     * Get github billing usage report org ({@code GET /organizations/{org}/settings/billing/usage}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingUsageReport getGithubBillingUsageReportOrg(final String org) throws IOException {
        return getGithubBillingUsageReportOrg(org, GitHubGetGithubBillingUsageReportOrgFilter.empty());
    }

    /**
     * Get github billing usage report org ({@code GET /organizations/{org}/settings/billing/usage}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingUsageReport getGithubBillingUsageReportOrg(
            final String org, final GitHubGetGithubBillingUsageReportOrgFilter filter) throws IOException {
        requireFlavor("billing/get-github-billing-usage-report-org", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_USAGE_REPORT_ORG, org).withQuery(filter.toQueryParameters()),
                GitHubBillingUsageReport.class);
    }

    /**
     * Get github billing usage summary report org ({@code GET /organizations/{org}/settings/billing/usage/summary}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingUsageSummaryReportOrg getGithubBillingUsageSummaryReportOrg(final String org)
            throws IOException {
        return getGithubBillingUsageSummaryReportOrg(org, GitHubGetGithubBillingUsageSummaryReportOrgFilter.empty());
    }

    /**
     * Get github billing usage summary report org ({@code GET /organizations/{org}/settings/billing/usage/summary}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingUsageSummaryReportOrg getGithubBillingUsageSummaryReportOrg(
            final String org, final GitHubGetGithubBillingUsageSummaryReportOrgFilter filter) throws IOException {
        requireFlavor("billing/get-github-billing-usage-summary-report-org", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_USAGE_SUMMARY_REPORT, org).withQuery(filter.toQueryParameters()),
                GitHubBillingUsageSummaryReportOrg.class);
    }

    /**
     * Get github billing ai credit usage report user ({@code GET /users/{username}/settings/billing/ai_credit/usage}).
     *
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingAiCreditUsageReportUser getGithubBillingAiCreditUsageReportUser(final String username)
            throws IOException {
        return getGithubBillingAiCreditUsageReportUser(
                username, GitHubGetGithubBillingAiCreditUsageReportUserFilter.empty());
    }

    /**
     * Get github billing ai credit usage report user ({@code GET /users/{username}/settings/billing/ai_credit/usage}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingAiCreditUsageReportUser getGithubBillingAiCreditUsageReportUser(
            final String username, final GitHubGetGithubBillingAiCreditUsageReportUserFilter filter)
            throws IOException {
        requireFlavor("billing/get-github-billing-ai-credit-usage-report-user", GitHubFlavor.CLOUD);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_AI_CREDIT_USAGE_REP_2, username).withQuery(filter.toQueryParameters()),
                GitHubBillingAiCreditUsageReportUser.class);
    }

    /**
     * Get github billing premium request usage report user ({@code GET
     * /users/{username}/settings/billing/premium_request/usage}).
     *
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingPremiumRequestUsageReportUser getGithubBillingPremiumRequestUsageReportUser(
            final String username) throws IOException {
        return getGithubBillingPremiumRequestUsageReportUser(
                username, GitHubGetGithubBillingPremiumRequestUsageReportUserFilter.empty());
    }

    /**
     * Get github billing premium request usage report user ({@code GET
     * /users/{username}/settings/billing/premium_request/usage}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingPremiumRequestUsageReportUser getGithubBillingPremiumRequestUsageReportUser(
            final String username, final GitHubGetGithubBillingPremiumRequestUsageReportUserFilter filter)
            throws IOException {
        requireFlavor("billing/get-github-billing-premium-request-usage-report-user", GitHubFlavor.CLOUD);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_PREMIUM_REQUEST_USA_2, username).withQuery(filter.toQueryParameters()),
                GitHubBillingPremiumRequestUsageReportUser.class);
    }

    /**
     * Get github billing usage report user ({@code GET /users/{username}/settings/billing/usage}).
     *
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingUsageReportUser getGithubBillingUsageReportUser(final String username) throws IOException {
        return getGithubBillingUsageReportUser(username, GitHubGetGithubBillingUsageReportUserFilter.empty());
    }

    /**
     * Get github billing usage report user ({@code GET /users/{username}/settings/billing/usage}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingUsageReportUser getGithubBillingUsageReportUser(
            final String username, final GitHubGetGithubBillingUsageReportUserFilter filter) throws IOException {
        requireFlavor("billing/get-github-billing-usage-report-user", GitHubFlavor.CLOUD);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_USAGE_REPORT_USER, username).withQuery(filter.toQueryParameters()),
                GitHubBillingUsageReportUser.class);
    }

    /**
     * Get github billing usage summary report user ({@code GET /users/{username}/settings/billing/usage/summary}).
     *
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingUsageSummaryReportUser getGithubBillingUsageSummaryReportUser(final String username)
            throws IOException {
        return getGithubBillingUsageSummaryReportUser(
                username, GitHubGetGithubBillingUsageSummaryReportUserFilter.empty());
    }

    /**
     * Get github billing usage summary report user ({@code GET /users/{username}/settings/billing/usage/summary}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubBillingUsageSummaryReportUser getGithubBillingUsageSummaryReportUser(
            final String username, final GitHubGetGithubBillingUsageSummaryReportUserFilter filter) throws IOException {
        requireFlavor("billing/get-github-billing-usage-summary-report-user", GitHubFlavor.CLOUD);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_USAGE_SUMMARY_REPOR_2, username).withQuery(filter.toQueryParameters()),
                GitHubBillingUsageSummaryReportUser.class);
    }

    /**
     * Get github billing ai credit usage report ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/ai_credit/usage}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingAiCreditUsageReportGhe getGithubBillingAiCreditUsageReportGhe(final String enterprise)
            throws IOException {
        return getGithubBillingAiCreditUsageReportGhe(
                enterprise, GitHubGetGithubBillingAiCreditUsageReportGheFilter.empty());
    }

    /**
     * Get github billing ai credit usage report ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/ai_credit/usage}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingAiCreditUsageReportGhe getGithubBillingAiCreditUsageReportGhe(
            final String enterprise, final GitHubGetGithubBillingAiCreditUsageReportGheFilter filter)
            throws IOException {
        requireFlavor("billing/get-github-billing-ai-credit-usage-report-ghe", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_AI_CREDIT_USAGE_REP_3, enterprise).withQuery(filter.toQueryParameters()),
                GitHubBillingAiCreditUsageReportGhe.class);
    }

    /**
     * Get github billing premium request usage report ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/premium_request/usage}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingPremiumRequestUsageReportGhe getGithubBillingPremiumRequestUsageReportGhe(
            final String enterprise) throws IOException {
        return getGithubBillingPremiumRequestUsageReportGhe(
                enterprise, GitHubGetGithubBillingPremiumRequestUsageReportGheFilter.empty());
    }

    /**
     * Get github billing premium request usage report ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/premium_request/usage}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingPremiumRequestUsageReportGhe getGithubBillingPremiumRequestUsageReportGhe(
            final String enterprise, final GitHubGetGithubBillingPremiumRequestUsageReportGheFilter filter)
            throws IOException {
        requireFlavor("billing/get-github-billing-premium-request-usage-report-ghe", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_PREMIUM_REQUEST_USA_3, enterprise).withQuery(filter.toQueryParameters()),
                GitHubBillingPremiumRequestUsageReportGhe.class);
    }

    /**
     * Get github billing usage report ghe ({@code GET /enterprises/{enterprise}/settings/billing/usage}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingUsageReport getGithubBillingUsageReportGhe(final String enterprise) throws IOException {
        return getGithubBillingUsageReportGhe(enterprise, GitHubGetGithubBillingUsageReportGheFilter.empty());
    }

    /**
     * Get github billing usage report ghe ({@code GET /enterprises/{enterprise}/settings/billing/usage}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingUsageReport getGithubBillingUsageReportGhe(
            final String enterprise, final GitHubGetGithubBillingUsageReportGheFilter filter) throws IOException {
        requireFlavor("billing/get-github-billing-usage-report-ghe", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_USAGE_REPORT_GHE, enterprise).withQuery(filter.toQueryParameters()),
                GitHubBillingUsageReport.class);
    }

    /**
     * Get github billing usage summary report ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/usage/summary}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingUsageSummaryReportGhe getGithubBillingUsageSummaryReportGhe(final String enterprise)
            throws IOException {
        return getGithubBillingUsageSummaryReportGhe(
                enterprise, GitHubGetGithubBillingUsageSummaryReportGheFilter.empty());
    }

    /**
     * Get github billing usage summary report ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/usage/summary}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingUsageSummaryReportGhe getGithubBillingUsageSummaryReportGhe(
            final String enterprise, final GitHubGetGithubBillingUsageSummaryReportGheFilter filter)
            throws IOException {
        requireFlavor("billing/get-github-billing-usage-summary-report-ghe", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_GITHUB_BILLING_USAGE_SUMMARY_REPOR_3, enterprise).withQuery(filter.toQueryParameters()),
                GitHubBillingUsageSummaryReportGhe.class);
    }
}
