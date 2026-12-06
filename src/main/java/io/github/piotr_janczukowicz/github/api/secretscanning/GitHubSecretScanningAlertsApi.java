package io.github.piotr_janczukowicz.github.api.secretscanning;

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
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubSecretScanningAlertsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ALERTS_FOR_ORG = PathTemplate.of("/orgs/{org}/secret-scanning/alerts");
    private static final PathTemplate LIST_ALERTS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/secret-scanning/alerts");
    private static final PathTemplate GET_ALERT =
            PathTemplate.of("/repos/{owner}/{repo}/secret-scanning/alerts/{alert_number}");
    private static final PathTemplate LIST_LOCATIONS_FOR_ALERT =
            PathTemplate.of("/repos/{owner}/{repo}/secret-scanning/alerts/{alert_number}/locations");
    private static final PathTemplate CREATE_PUSH_PROTECTION_BYPASS =
            PathTemplate.of("/repos/{owner}/{repo}/secret-scanning/push-protection-bypasses");
    private static final PathTemplate GET_SCAN_HISTORY =
            PathTemplate.of("/repos/{owner}/{repo}/secret-scanning/scan-history");
    private static final PathTemplate LIST_ALERTS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/secret-scanning/alerts");
    private static final PathTemplate LIST_PUBLIC_MONITORING_ALERTS_FOR_ENTERP =
            PathTemplate.of("/enterprises/{enterprise}/secret-scanning/public-monitoring-alerts");
    private static final PathTemplate GET_PUBLIC_MONITORING_ALERT_FOR_ENTERPRI =
            PathTemplate.of("/enterprises/{enterprise}/secret-scanning/public-monitoring-alerts/{alert_number}");
    private static final JsonType<List<GitHubOrganizationSecretScanningAlert>>
            ORGANIZATION_SECRET_SCANNING_ALERT_LIST_TYPE =
                    JsonTypes.listOf(GitHubOrganizationSecretScanningAlert.class);
    private static final JsonType<List<GitHubSecretScanningAlert>> SECRET_SCANNING_ALERT_LIST_TYPE =
            JsonTypes.listOf(GitHubSecretScanningAlert.class);
    private static final JsonType<List<GitHubSecretScanningLocation>> SECRET_SCANNING_LOCATION_LIST_TYPE =
            JsonTypes.listOf(GitHubSecretScanningLocation.class);
    private static final JsonType<List<GitHubPublicMonitoringAlert>> PUBLIC_MONITORING_ALERT_LIST_TYPE =
            JsonTypes.listOf(GitHubPublicMonitoringAlert.class);
    private static final GitHubListSpec<GitHubOrganizationSecretScanningAlert>
            ORGANIZATION_SECRET_SCANNING_ALERT_CURSOR_SPEC = GitHubListSpec.array(
                    Set.of(GitHubPageRequestKind.CURSOR), ORGANIZATION_SECRET_SCANNING_ALERT_LIST_TYPE);
    private static final GitHubListSpec<GitHubSecretScanningAlert> SECRET_SCANNING_ALERT_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), SECRET_SCANNING_ALERT_LIST_TYPE);
    private static final GitHubListSpec<GitHubSecretScanningLocation> SECRET_SCANNING_LOCATION_SPEC =
            GitHubListSpec.pages(SECRET_SCANNING_LOCATION_LIST_TYPE);
    private static final GitHubListSpec<GitHubPublicMonitoringAlert> PUBLIC_MONITORING_ALERT_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), PUBLIC_MONITORING_ALERT_LIST_TYPE);

    public GitHubSecretScanningAlertsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/secret-scanning/alerts}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSecretScanningAlert> listAlertsForOrg(final String org) throws IOException {
        return listAlertsForOrg(org, GitHubListSecretScanningAlertsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/secret-scanning/alerts}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSecretScanningAlert> listAlertsForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return listAlertsForOrg(org, GitHubListSecretScanningAlertsFilter.empty(), request);
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/secret-scanning/alerts}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSecretScanningAlert> listAlertsForOrg(
            final String org, final GitHubListSecretScanningAlertsFilter filter) throws IOException {
        return listAlertsForOrg(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/secret-scanning/alerts}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSecretScanningAlert> listAlertsForOrg(
            final String org, final GitHubListSecretScanningAlertsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERTS_FOR_ORG,
                filter.toQueryParameters(),
                request,
                ORGANIZATION_SECRET_SCANNING_ALERT_CURSOR_SPEC,
                org);
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/secret-scanning/alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSecretScanningAlert> listAlertsForRepo(final String owner, final String repo)
            throws IOException {
        return listAlertsForRepo(
                owner, repo, GitHubListSecretScanningAlertsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/secret-scanning/alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSecretScanningAlert> listAlertsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listAlertsForRepo(owner, repo, GitHubListSecretScanningAlertsFilter.empty(), request);
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/secret-scanning/alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSecretScanningAlert> listAlertsForRepo(
            final String owner, final String repo, final GitHubListSecretScanningAlertsFilter filter)
            throws IOException {
        return listAlertsForRepo(owner, repo, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/secret-scanning/alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSecretScanningAlert> listAlertsForRepo(
            final String owner,
            final String repo,
            final GitHubListSecretScanningAlertsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERTS_FOR_REPO,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_ALERT_CURSOR_SPEC,
                owner,
                repo);
    }

    /**
     * Get alert ({@code GET /repos/{owner}/{repo}/secret-scanning/alerts/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubSecretScanningAlertWithMetadata> getAlert(
            final String owner, final String repo, final long alertNumber) throws IOException {
        return getAlert(owner, repo, alertNumber, GitHubGetSecretScanningAlertFilter.empty());
    }

    /**
     * Get alert ({@code GET /repos/{owner}/{repo}/secret-scanning/alerts/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubSecretScanningAlertWithMetadata> getAlert(
            final String owner,
            final String repo,
            final long alertNumber,
            final GitHubGetSecretScanningAlertFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_ALERT, owner, repo, alertNumber).withQuery(filter.toQueryParameters()),
                GitHubSecretScanningAlertWithMetadata.class);
    }

    /**
     * Update alert ({@code PATCH /repos/{owner}/{repo}/secret-scanning/alerts/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubSecretScanningAlertWithMetadata updateAlert(
            final String owner,
            final String repo,
            final long alertNumber,
            final GitHubUpdateSecretScanningAlertPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ALERT, owner, repo, alertNumber), payload),
                GitHubSecretScanningAlertWithMetadata.class);
    }

    /**
     * List locations for alert ({@code GET /repos/{owner}/{repo}/secret-scanning/alerts/{alert_number}/locations}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSecretScanningLocation> listLocationsForAlert(
            final String owner, final String repo, final long alertNumber) throws IOException {
        return listLocationsForAlert(owner, repo, alertNumber, GitHubPageRequest.byPage());
    }

    /**
     * List locations for alert ({@code GET /repos/{owner}/{repo}/secret-scanning/alerts/{alert_number}/locations}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSecretScanningLocation> listLocationsForAlert(
            final String owner, final String repo, final long alertNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_LOCATIONS_FOR_ALERT, Map.of(), request, SECRET_SCANNING_LOCATION_SPEC, owner, repo, alertNumber);
    }

    /**
     * Create push protection bypass ({@code POST /repos/{owner}/{repo}/secret-scanning/push-protection-bypasses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubSecretScanningPushProtectionBypass createPushProtectionBypass(
            final String owner, final String repo, final GitHubCreatePushProtectionBypassPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_PUSH_PROTECTION_BYPASS, owner, repo), payload),
                GitHubSecretScanningPushProtectionBypass.class);
    }

    /**
     * Get scan history ({@code GET /repos/{owner}/{repo}/secret-scanning/scan-history}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubSecretScanningScanHistory getScanHistory(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_SCAN_HISTORY, owner, repo), GitHubSecretScanningScanHistory.class);
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/secret-scanning/alerts}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSecretScanningAlert> listAlertsForEnterprise(final String enterprise)
            throws IOException {
        return listAlertsForEnterprise(
                enterprise, GitHubListAlertsForEnterpriseFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/secret-scanning/alerts}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSecretScanningAlert> listAlertsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listAlertsForEnterprise(enterprise, GitHubListAlertsForEnterpriseFilter.empty(), request);
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/secret-scanning/alerts}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSecretScanningAlert> listAlertsForEnterprise(
            final String enterprise, final GitHubListAlertsForEnterpriseFilter filter) throws IOException {
        return listAlertsForEnterprise(enterprise, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/secret-scanning/alerts}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSecretScanningAlert> listAlertsForEnterprise(
            final String enterprise, final GitHubListAlertsForEnterpriseFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("secret-scanning/list-alerts-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERTS_FOR_ENTERPRISE,
                filter.toQueryParameters(),
                request,
                ORGANIZATION_SECRET_SCANNING_ALERT_CURSOR_SPEC,
                enterprise);
    }

    /**
     * List public monitoring alerts for enterprise ({@code GET
     * /enterprises/{enterprise}/secret-scanning/public-monitoring-alerts}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubPublicMonitoringAlert> listPublicMonitoringAlertsForEnterprise(final String enterprise)
            throws IOException {
        return listPublicMonitoringAlertsForEnterprise(
                enterprise, GitHubListPublicMonitoringAlertsForEnterpriseFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List public monitoring alerts for enterprise ({@code GET
     * /enterprises/{enterprise}/secret-scanning/public-monitoring-alerts}).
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
    public GitHubPage<GitHubPublicMonitoringAlert> listPublicMonitoringAlertsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listPublicMonitoringAlertsForEnterprise(
                enterprise, GitHubListPublicMonitoringAlertsForEnterpriseFilter.empty(), request);
    }

    /**
     * List public monitoring alerts for enterprise ({@code GET
     * /enterprises/{enterprise}/secret-scanning/public-monitoring-alerts}).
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
    public GitHubPage<GitHubPublicMonitoringAlert> listPublicMonitoringAlertsForEnterprise(
            final String enterprise, final GitHubListPublicMonitoringAlertsForEnterpriseFilter filter)
            throws IOException {
        return listPublicMonitoringAlertsForEnterprise(enterprise, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List public monitoring alerts for enterprise ({@code GET
     * /enterprises/{enterprise}/secret-scanning/public-monitoring-alerts}).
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
    public GitHubPage<GitHubPublicMonitoringAlert> listPublicMonitoringAlertsForEnterprise(
            final String enterprise,
            final GitHubListPublicMonitoringAlertsForEnterpriseFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("secret-scanning/list-public-monitoring-alerts-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PUBLIC_MONITORING_ALERTS_FOR_ENTERP,
                filter.toQueryParameters(),
                request,
                PUBLIC_MONITORING_ALERT_CURSOR_SPEC,
                enterprise);
    }

    /**
     * Get public monitoring alert for enterprise ({@code GET
     * /enterprises/{enterprise}/secret-scanning/public-monitoring-alerts/{alert_number}}).
     *
     * @param enterprise the enterprise
     * @param alertNumber the alert number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubPublicMonitoringAlert> getPublicMonitoringAlertForEnterprise(
            final String enterprise, final long alertNumber) throws IOException {
        requireFlavor("secret-scanning/get-public-monitoring-alert-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(
                get(GET_PUBLIC_MONITORING_ALERT_FOR_ENTERPRI, enterprise, alertNumber),
                GitHubPublicMonitoringAlert.class);
    }

    /**
     * Update public monitoring alert for enterprise ({@code PATCH
     * /enterprises/{enterprise}/secret-scanning/public-monitoring-alerts/{alert_number}}).
     *
     * @param enterprise the enterprise
     * @param alertNumber the alert number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPublicMonitoringAlert updatePublicMonitoringAlertForEnterprise(
            final String enterprise,
            final long alertNumber,
            final GitHubUpdatePublicMonitoringAlertForEnterprisePayload payload)
            throws IOException {
        requireFlavor("secret-scanning/update-public-monitoring-alert-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_PUBLIC_MONITORING_ALERT_FOR_ENTERPRI, enterprise, alertNumber), payload),
                GitHubPublicMonitoringAlert.class);
    }
}
