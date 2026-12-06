package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class GitHubCopilotUsageMetricsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final PathTemplate COPILOT_ENTERPRISE_ONE_DAY_USAGE_METRICS =
            PathTemplate.of("/enterprises/{enterprise}/copilot/metrics/reports/enterprise-1-day");
    private static final PathTemplate COPILOT_ENTERPRISE_USAGE_METRICS =
            PathTemplate.of("/enterprises/{enterprise}/copilot/metrics/reports/enterprise-28-day/latest");
    private static final PathTemplate COPILOT_ENTERPRISE_REPOS_ONE_DAY_REPORT =
            PathTemplate.of("/enterprises/{enterprise}/copilot/metrics/reports/repos-1-day");
    private static final PathTemplate COPILOT_ENTERPRISE_USER_TEAMS_ONE_DAY_RE =
            PathTemplate.of("/enterprises/{enterprise}/copilot/metrics/reports/user-teams-1-day");
    private static final PathTemplate COPILOT_USERS_ONE_DAY_USAGE_METRICS =
            PathTemplate.of("/enterprises/{enterprise}/copilot/metrics/reports/users-1-day");
    private static final PathTemplate COPILOT_USERS_USAGE_METRICS =
            PathTemplate.of("/enterprises/{enterprise}/copilot/metrics/reports/users-28-day/latest");
    private static final PathTemplate COPILOT_ORGANIZATION_ONE_DAY_USAGE_METRI =
            PathTemplate.of("/orgs/{org}/copilot/metrics/reports/organization-1-day");
    private static final PathTemplate COPILOT_ORGANIZATION_USAGE_METRICS =
            PathTemplate.of("/orgs/{org}/copilot/metrics/reports/organization-28-day/latest");
    private static final PathTemplate COPILOT_ORGANIZATION_REPOS_ONE_DAY_REPOR =
            PathTemplate.of("/orgs/{org}/copilot/metrics/reports/repos-1-day");
    private static final PathTemplate COPILOT_ORGANIZATION_USER_TEAMS_ONE_DAY =
            PathTemplate.of("/orgs/{org}/copilot/metrics/reports/user-teams-1-day");
    private static final PathTemplate COPILOT_ORGANIZATION_USERS_ONE_DAY_USAGE =
            PathTemplate.of("/orgs/{org}/copilot/metrics/reports/users-1-day");
    private static final PathTemplate COPILOT_ORGANIZATION_USERS_USAGE_METRICS =
            PathTemplate.of("/orgs/{org}/copilot/metrics/reports/users-28-day/latest");
    private static final PathTemplate GET_USAGE_RECORDS =
            PathTemplate.of("/enterprises/{enterprise}/copilot/usage-records");
    private static final JsonType<List<GitHubGetUsageRecordsItem>> GET_USAGE_RECORDS_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubGetUsageRecordsItem.class);
    private static final GitHubListSpec<GitHubGetUsageRecordsItem> GET_USAGE_RECORDS_ITEM_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), GET_USAGE_RECORDS_ITEM_LIST_TYPE);

    public GitHubCopilotUsageMetricsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Copilot enterprise one day usage metrics ({@code GET
     * /enterprises/{enterprise}/copilot/metrics/reports/enterprise-1-day}).
     *
     * @param enterprise the enterprise
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotUsageMetrics1DayReport copilotEnterpriseOneDayUsageMetrics(
            final String enterprise, final GitHubCopilotEnterpriseOneDayUsageMetricsFilter filter) throws IOException {
        requireFlavor("copilot/copilot-enterprise-one-day-usage-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(COPILOT_ENTERPRISE_ONE_DAY_USAGE_METRICS, enterprise).withQuery(filter.toQueryParameters()),
                GitHubCopilotUsageMetrics1DayReport.class);
    }

    /**
     * Copilot enterprise usage metrics ({@code GET
     * /enterprises/{enterprise}/copilot/metrics/reports/enterprise-28-day/latest}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotUsageMetrics28DayReport copilotEnterpriseUsageMetrics(final String enterprise)
            throws IOException {
        requireFlavor("copilot/copilot-enterprise-usage-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(COPILOT_ENTERPRISE_USAGE_METRICS, enterprise), GitHubCopilotUsageMetrics28DayReport.class);
    }

    /**
     * Copilot enterprise repos one day report ({@code GET
     * /enterprises/{enterprise}/copilot/metrics/reports/repos-1-day}).
     *
     * @param enterprise the enterprise
     * @param filter the query parameters
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotUsageMetrics1DayReport> copilotEnterpriseReposOneDayReport(
            final String enterprise, final GitHubCopilotEnterpriseReposOneDayReportFilter filter) throws IOException {
        requireFlavor("copilot/copilot-enterprise-repos-one-day-report", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetchOptional(
                get(COPILOT_ENTERPRISE_REPOS_ONE_DAY_REPORT, enterprise).withQuery(filter.toQueryParameters()),
                GitHubCopilotUsageMetrics1DayReport.class);
    }

    /**
     * Copilot enterprise user teams one day report ({@code GET
     * /enterprises/{enterprise}/copilot/metrics/reports/user-teams-1-day}).
     *
     * @param enterprise the enterprise
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotUsageMetrics1DayReport copilotEnterpriseUserTeamsOneDayReport(
            final String enterprise, final GitHubCopilotEnterpriseUserTeamsOneDayReportFilter filter)
            throws IOException {
        requireFlavor("copilot/copilot-enterprise-user-teams-one-day-report", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(COPILOT_ENTERPRISE_USER_TEAMS_ONE_DAY_RE, enterprise).withQuery(filter.toQueryParameters()),
                GitHubCopilotUsageMetrics1DayReport.class);
    }

    /**
     * Copilot users one day usage metrics ({@code GET /enterprises/{enterprise}/copilot/metrics/reports/users-1-day}).
     *
     * @param enterprise the enterprise
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotUsageMetrics1DayReport copilotUsersOneDayUsageMetrics(
            final String enterprise, final GitHubCopilotUsersOneDayUsageMetricsFilter filter) throws IOException {
        requireFlavor("copilot/copilot-users-one-day-usage-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(COPILOT_USERS_ONE_DAY_USAGE_METRICS, enterprise).withQuery(filter.toQueryParameters()),
                GitHubCopilotUsageMetrics1DayReport.class);
    }

    /**
     * Copilot users usage metrics ({@code GET /enterprises/{enterprise}/copilot/metrics/reports/users-28-day/latest}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotUsageMetrics28DayReport copilotUsersUsageMetrics(final String enterprise) throws IOException {
        requireFlavor("copilot/copilot-users-usage-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(COPILOT_USERS_USAGE_METRICS, enterprise), GitHubCopilotUsageMetrics28DayReport.class);
    }

    /**
     * Copilot organization one day usage metrics ({@code GET /orgs/{org}/copilot/metrics/reports/organization-1-day}).
     *
     * @param org the org
     * @param filter the query parameters
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotUsageMetrics1DayReport> copilotOrganizationOneDayUsageMetrics(
            final String org, final GitHubCopilotOrganizationOneDayUsageMetricsFilter filter) throws IOException {
        requireFlavor("copilot/copilot-organization-one-day-usage-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetchOptional(
                get(COPILOT_ORGANIZATION_ONE_DAY_USAGE_METRI, org).withQuery(filter.toQueryParameters()),
                GitHubCopilotUsageMetrics1DayReport.class);
    }

    /**
     * Copilot organization usage metrics ({@code GET /orgs/{org}/copilot/metrics/reports/organization-28-day/latest}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotUsageMetrics28DayReport copilotOrganizationUsageMetrics(final String org) throws IOException {
        requireFlavor("copilot/copilot-organization-usage-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(COPILOT_ORGANIZATION_USAGE_METRICS, org), GitHubCopilotUsageMetrics28DayReport.class);
    }

    /**
     * Copilot organization repos one day report ({@code GET /orgs/{org}/copilot/metrics/reports/repos-1-day}).
     *
     * @param org the org
     * @param filter the query parameters
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotUsageMetrics1DayReport> copilotOrganizationReposOneDayReport(
            final String org, final GitHubCopilotOrganizationReposOneDayReportFilter filter) throws IOException {
        requireFlavor("copilot/copilot-organization-repos-one-day-report", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetchOptional(
                get(COPILOT_ORGANIZATION_REPOS_ONE_DAY_REPOR, org).withQuery(filter.toQueryParameters()),
                GitHubCopilotUsageMetrics1DayReport.class);
    }

    /**
     * Copilot organization user teams one day report ({@code GET
     * /orgs/{org}/copilot/metrics/reports/user-teams-1-day}).
     *
     * @param org the org
     * @param filter the query parameters
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotUsageMetrics1DayReport> copilotOrganizationUserTeamsOneDayReport(
            final String org, final GitHubCopilotOrganizationUserTeamsOneDayReportFilter filter) throws IOException {
        requireFlavor("copilot/copilot-organization-user-teams-one-day-report", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetchOptional(
                get(COPILOT_ORGANIZATION_USER_TEAMS_ONE_DAY, org).withQuery(filter.toQueryParameters()),
                GitHubCopilotUsageMetrics1DayReport.class);
    }

    /**
     * Copilot organization users one day usage metrics ({@code GET /orgs/{org}/copilot/metrics/reports/users-1-day}).
     *
     * @param org the org
     * @param filter the query parameters
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotUsageMetrics1DayReport> copilotOrganizationUsersOneDayUsageMetrics(
            final String org, final GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter filter) throws IOException {
        requireFlavor(
                "copilot/copilot-organization-users-one-day-usage-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetchOptional(
                get(COPILOT_ORGANIZATION_USERS_ONE_DAY_USAGE, org).withQuery(filter.toQueryParameters()),
                GitHubCopilotUsageMetrics1DayReport.class);
    }

    /**
     * Copilot organization users usage metrics ({@code GET /orgs/{org}/copilot/metrics/reports/users-28-day/latest}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotUsageMetrics28DayReport copilotOrganizationUsersUsageMetrics(final String org)
            throws IOException {
        requireFlavor("copilot/copilot-organization-users-usage-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(COPILOT_ORGANIZATION_USERS_USAGE_METRICS, org), GitHubCopilotUsageMetrics28DayReport.class);
    }

    /**
     * Get usage records ({@code GET /enterprises/{enterprise}/copilot/usage-records}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubGetUsageRecordsItem> getUsageRecords(final String enterprise) throws IOException {
        return getUsageRecords(enterprise, GitHubGetUsageRecordsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * Get usage records ({@code GET /enterprises/{enterprise}/copilot/usage-records}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubGetUsageRecordsItem> getUsageRecords(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return getUsageRecords(enterprise, GitHubGetUsageRecordsFilter.empty(), request);
    }

    /**
     * Get usage records ({@code GET /enterprises/{enterprise}/copilot/usage-records}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubGetUsageRecordsItem> getUsageRecords(
            final String enterprise, final GitHubGetUsageRecordsFilter filter) throws IOException {
        return getUsageRecords(enterprise, filter, GitHubPageRequest.byCursor());
    }

    /**
     * Get usage records ({@code GET /enterprises/{enterprise}/copilot/usage-records}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubGetUsageRecordsItem> getUsageRecords(
            final String enterprise, final GitHubGetUsageRecordsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("copilot/get-usage-records", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, "request");
        return list(
                GET_USAGE_RECORDS, filter.toQueryParameters(), request, GET_USAGE_RECORDS_ITEM_CURSOR_SPEC, enterprise);
    }
}
