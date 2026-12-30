package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class GitHubCodeScanningAlertsApi extends GitHubResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String OPERATION_CODE_SCANNING_GET_CODEQL_DATABASE = "code-scanning/get-codeql-database";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_LANGUAGE = "language";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate GET_AI_SCAN_ENABLEMENT_FOR_ORG =
            PathTemplate.of("/orgs/{org}/code-scanning/ai-scan");
    private static final PathTemplate LIST_ALERTS_FOR_ORG = PathTemplate.of("/orgs/{org}/code-scanning/alerts");
    private static final PathTemplate CREATE_AGENTIC_AUTOFIX =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/agentic-autofixes");
    private static final PathTemplate GET_AI_SCAN_ENABLEMENT =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/ai-scan");
    private static final PathTemplate LIST_ALERTS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/alerts");
    private static final PathTemplate GET_ALERT =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/alerts/{alert_number}");
    private static final PathTemplate GET_AUTOFIX =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/autofix");
    private static final PathTemplate COMMIT_AUTOFIX =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/autofix/commits");
    private static final PathTemplate LIST_ALERT_INSTANCES =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/instances");
    private static final PathTemplate LIST_RECENT_ANALYSES =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/analyses");
    private static final PathTemplate GET_ANALYSIS =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/analyses/{analysis_id}");
    private static final PathTemplate LIST_CODEQL_DATABASES =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/codeql/databases");
    private static final PathTemplate GET_CODEQL_DATABASE =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/codeql/databases/{language}");
    private static final PathTemplate CREATE_VARIANT_ANALYSIS =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/codeql/variant-analyses");
    private static final PathTemplate GET_VARIANT_ANALYSIS =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/codeql/variant-analyses/{codeql_variant_analysis_id}");
    private static final PathTemplate GET_VARIANT_ANALYSIS_REPO_TASK = PathTemplate.of(
            "/repos/{owner}/{repo}/code-scanning/codeql/variant-analyses/{codeql_variant_analysis_id}/repos/{repo_owner}/{repo_name}");
    private static final PathTemplate GET_DEFAULT_SETUP =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/default-setup");
    private static final PathTemplate UPLOAD_SARIF = PathTemplate.of("/repos/{owner}/{repo}/code-scanning/sarifs");
    private static final PathTemplate GET_SARIF =
            PathTemplate.of("/repos/{owner}/{repo}/code-scanning/sarifs/{sarif_id}");
    private static final PathTemplate LIST_ALERTS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/code-scanning/alerts");
    private static final JsonType<List<GitHubCodeScanningOrganizationAlertItems>>
            CODE_SCANNING_ORGANIZATION_ALERT_ITEMS_LIST_TYPE =
                    JsonTypes.listOf(GitHubCodeScanningOrganizationAlertItems.class);
    private static final JsonType<List<GitHubCodeScanningAlertItems>> CODE_SCANNING_ALERT_ITEMS_LIST_TYPE =
            JsonTypes.listOf(GitHubCodeScanningAlertItems.class);
    private static final JsonType<List<GitHubCodeScanningAlertInstanceList>>
            CODE_SCANNING_ALERT_INSTANCE_LIST_LIST_TYPE = JsonTypes.listOf(GitHubCodeScanningAlertInstanceList.class);
    private static final JsonType<List<GitHubCodeScanningAnalysis>> CODE_SCANNING_ANALYSIS_LIST_TYPE =
            JsonTypes.listOf(GitHubCodeScanningAnalysis.class);
    private static final JsonType<List<GitHubCodeScanningCodeqlDatabase>> CODE_SCANNING_CODEQL_DATABASE_LIST_TYPE =
            JsonTypes.listOf(GitHubCodeScanningCodeqlDatabase.class);
    private static final GitHubListSpec<GitHubCodeScanningOrganizationAlertItems>
            CODE_SCANNING_ORGANIZATION_ALERT_ITEMS_CURSOR_SPEC = GitHubListSpec.array(
                    Set.of(GitHubPageRequestKind.CURSOR), CODE_SCANNING_ORGANIZATION_ALERT_ITEMS_LIST_TYPE);
    private static final GitHubListSpec<GitHubCodeScanningAlertItems> CODE_SCANNING_ALERT_ITEMS_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), CODE_SCANNING_ALERT_ITEMS_LIST_TYPE);
    private static final GitHubListSpec<GitHubCodeScanningAlertInstanceList> CODE_SCANNING_ALERT_INSTANCE_LIST_SPEC =
            GitHubListSpec.pages(CODE_SCANNING_ALERT_INSTANCE_LIST_LIST_TYPE);
    private static final GitHubListSpec<GitHubCodeScanningAnalysis> CODE_SCANNING_ANALYSIS_SPEC =
            GitHubListSpec.pages(CODE_SCANNING_ANALYSIS_LIST_TYPE);

    public GitHubCodeScanningAlertsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get ai scan enablement for org ({@code GET /orgs/{org}/code-scanning/ai-scan}).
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
    public GitHubCodeScanningAiScanOrgSettings getAiScanEnablementForOrg(final String org) throws IOException {
        requireFlavor("code-scanning/get-ai-scan-enablement-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_AI_SCAN_ENABLEMENT_FOR_ORG, org), GitHubCodeScanningAiScanOrgSettings.class);
    }

    /**
     * Update ai scan enablement for org ({@code PATCH /orgs/{org}/code-scanning/ai-scan}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodeScanningAiScanOrgSettings updateAiScanEnablementForOrg(
            final String org, final GitHubCodeScanningAiScanOrgEnablementUpdate payload) throws IOException {
        requireFlavor("code-scanning/update-ai-scan-enablement-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_AI_SCAN_ENABLEMENT_FOR_ORG, org), payload),
                GitHubCodeScanningAiScanOrgSettings.class);
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/code-scanning/alerts}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeScanningOrganizationAlertItems> listAlertsForOrg(final String org) throws IOException {
        return listAlertsForOrg(org, GitHubListAlertsForOrgFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/code-scanning/alerts}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeScanningOrganizationAlertItems> listAlertsForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return listAlertsForOrg(org, GitHubListAlertsForOrgFilter.empty(), request);
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/code-scanning/alerts}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeScanningOrganizationAlertItems> listAlertsForOrg(
            final String org, final GitHubListAlertsForOrgFilter filter) throws IOException {
        return listAlertsForOrg(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for org ({@code GET /orgs/{org}/code-scanning/alerts}).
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
    public GitHubPage<GitHubCodeScanningOrganizationAlertItems> listAlertsForOrg(
            final String org, final GitHubListAlertsForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERTS_FOR_ORG,
                filter.toQueryParameters(),
                request,
                CODE_SCANNING_ORGANIZATION_ALERT_ITEMS_CURSOR_SPEC,
                org);
    }

    /**
     * Create agentic autofix ({@code POST /repos/{owner}/{repo}/code-scanning/agentic-autofixes}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void createAgenticAutofix(
            final String owner, final String repo, final GitHubCreateAgenticAutofixPayload payload) throws IOException {
        requireFlavor("code-scanning/create-agentic-autofix", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(CREATE_AGENTIC_AUTOFIX, owner, repo), payload));
    }

    /**
     * Get ai scan enablement ({@code GET /repos/{owner}/{repo}/code-scanning/ai-scan}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodeScanningAiScanEnablement getAiScanEnablement(final String owner, final String repo)
            throws IOException {
        requireFlavor("code-scanning/get-ai-scan-enablement", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_AI_SCAN_ENABLEMENT, owner, repo), GitHubCodeScanningAiScanEnablement.class);
    }

    /**
     * Update ai scan enablement ({@code PATCH /repos/{owner}/{repo}/code-scanning/ai-scan}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodeScanningAiScanEnablement updateAiScanEnablement(
            final String owner, final String repo, final GitHubCodeScanningAiScanEnablementUpdate payload)
            throws IOException {
        requireFlavor("code-scanning/update-ai-scan-enablement", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_AI_SCAN_ENABLEMENT, owner, repo), payload),
                GitHubCodeScanningAiScanEnablement.class);
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/code-scanning/alerts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeScanningAlertItems> listAlertsForRepo(final String owner, final String repo)
            throws IOException {
        return listAlertsForRepo(owner, repo, GitHubListAlertsForRepoFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/code-scanning/alerts}).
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
    public GitHubPage<GitHubCodeScanningAlertItems> listAlertsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listAlertsForRepo(owner, repo, GitHubListAlertsForRepoFilter.empty(), request);
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/code-scanning/alerts}).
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
    public GitHubPage<GitHubCodeScanningAlertItems> listAlertsForRepo(
            final String owner, final String repo, final GitHubListAlertsForRepoFilter filter) throws IOException {
        return listAlertsForRepo(owner, repo, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for repo ({@code GET /repos/{owner}/{repo}/code-scanning/alerts}).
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
    public GitHubPage<GitHubCodeScanningAlertItems> listAlertsForRepo(
            final String owner,
            final String repo,
            final GitHubListAlertsForRepoFilter filter,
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
                CODE_SCANNING_ALERT_ITEMS_CURSOR_SPEC,
                owner,
                repo);
    }

    /**
     * Get alert ({@code GET /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeScanningAlert> getAlert(final String owner, final String repo, final long alertNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_ALERT, owner, repo, alertNumber), GitHubCodeScanningAlert.class);
    }

    /**
     * Update alert ({@code PATCH /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}}).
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
    public GitHubCodeScanningAlert updateAlert(
            final String owner, final String repo, final long alertNumber, final GitHubUpdateAlertPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ALERT, owner, repo, alertNumber), payload), GitHubCodeScanningAlert.class);
    }

    /**
     * Get autofix ({@code GET /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/autofix}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodeScanningAutofix> getAutofix(final String owner, final String repo, final long alertNumber)
            throws IOException {
        requireFlavor("code-scanning/get-autofix", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_AUTOFIX, owner, repo, alertNumber), GitHubCodeScanningAutofix.class);
    }

    /**
     * Create autofix ({@code POST /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/autofix}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodeScanningAutofix createAutofix(final String owner, final String repo, final long alertNumber)
            throws IOException {
        requireFlavor("code-scanning/create-autofix", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(GET_AUTOFIX, owner, repo, alertNumber), GitHubCodeScanningAutofix.class);
    }

    /**
     * Commit autofix ({@code POST /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/autofix/commits}).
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
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodeScanningAutofixCommitsResponse commitAutofix(
            final String owner,
            final String repo,
            final long alertNumber,
            final GitHubCodeScanningAutofixCommits payload)
            throws IOException {
        requireFlavor("code-scanning/commit-autofix", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(COMMIT_AUTOFIX, owner, repo, alertNumber), payload),
                GitHubCodeScanningAutofixCommitsResponse.class);
    }

    /**
     * Commit autofix ({@code POST /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/autofix/commits}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodeScanningAutofixCommitsResponse commitAutofix(
            final String owner, final String repo, final long alertNumber) throws IOException {
        requireFlavor("code-scanning/commit-autofix", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                post(COMMIT_AUTOFIX, owner, repo, alertNumber), GitHubCodeScanningAutofixCommitsResponse.class);
    }

    /**
     * List alert instances ({@code GET /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/instances}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeScanningAlertInstanceList> listAlertInstances(
            final String owner, final String repo, final long alertNumber) throws IOException {
        return listAlertInstances(
                owner, repo, alertNumber, GitHubListAlertInstancesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List alert instances ({@code GET /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/instances}).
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
    public GitHubPage<GitHubCodeScanningAlertInstanceList> listAlertInstances(
            final String owner, final String repo, final long alertNumber, final GitHubPageRequest request)
            throws IOException {
        return listAlertInstances(owner, repo, alertNumber, GitHubListAlertInstancesFilter.empty(), request);
    }

    /**
     * List alert instances ({@code GET /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/instances}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeScanningAlertInstanceList> listAlertInstances(
            final String owner, final String repo, final long alertNumber, final GitHubListAlertInstancesFilter filter)
            throws IOException {
        return listAlertInstances(owner, repo, alertNumber, filter, GitHubPageRequest.byPage());
    }

    /**
     * List alert instances ({@code GET /repos/{owner}/{repo}/code-scanning/alerts/{alert_number}/instances}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeScanningAlertInstanceList> listAlertInstances(
            final String owner,
            final String repo,
            final long alertNumber,
            final GitHubListAlertInstancesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERT_INSTANCES,
                filter.toQueryParameters(),
                request,
                CODE_SCANNING_ALERT_INSTANCE_LIST_SPEC,
                owner,
                repo,
                alertNumber);
    }

    /**
     * List recent analyses ({@code GET /repos/{owner}/{repo}/code-scanning/analyses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeScanningAnalysis> listRecentAnalyses(final String owner, final String repo)
            throws IOException {
        return listRecentAnalyses(owner, repo, GitHubListRecentAnalysesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List recent analyses ({@code GET /repos/{owner}/{repo}/code-scanning/analyses}).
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
    public GitHubPage<GitHubCodeScanningAnalysis> listRecentAnalyses(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listRecentAnalyses(owner, repo, GitHubListRecentAnalysesFilter.empty(), request);
    }

    /**
     * List recent analyses ({@code GET /repos/{owner}/{repo}/code-scanning/analyses}).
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
    public GitHubPage<GitHubCodeScanningAnalysis> listRecentAnalyses(
            final String owner, final String repo, final GitHubListRecentAnalysesFilter filter) throws IOException {
        return listRecentAnalyses(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List recent analyses ({@code GET /repos/{owner}/{repo}/code-scanning/analyses}).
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
    public GitHubPage<GitHubCodeScanningAnalysis> listRecentAnalyses(
            final String owner,
            final String repo,
            final GitHubListRecentAnalysesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_RECENT_ANALYSES, filter.toQueryParameters(), request, CODE_SCANNING_ANALYSIS_SPEC, owner, repo);
    }

    /**
     * Get analysis ({@code GET /repos/{owner}/{repo}/code-scanning/analyses/{analysis_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param analysisId the analysis id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeScanningAnalysis> getAnalysis(
            final String owner, final String repo, final long analysisId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_ANALYSIS, owner, repo, analysisId), GitHubCodeScanningAnalysis.class);
    }

    /**
     * Get analysis sarif ({@code GET /repos/{owner}/{repo}/code-scanning/analyses/{analysis_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param analysisId the analysis id
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> getAnalysisSarif(final String owner, final String repo, final long analysisId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return findText(get(GET_ANALYSIS, owner, repo, analysisId).withHeader(PARAM_ACCEPT, "application/sarif+json"));
    }

    /**
     * Delete analysis ({@code DELETE /repos/{owner}/{repo}/code-scanning/analyses/{analysis_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param analysisId the analysis id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCodeScanningAnalysisDeletion deleteAnalysis(
            final String owner, final String repo, final long analysisId) throws IOException {
        return deleteAnalysis(owner, repo, analysisId, GitHubDeleteAnalysisFilter.empty());
    }

    /**
     * Delete analysis ({@code DELETE /repos/{owner}/{repo}/code-scanning/analyses/{analysis_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param analysisId the analysis id
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCodeScanningAnalysisDeletion deleteAnalysis(
            final String owner, final String repo, final long analysisId, final GitHubDeleteAnalysisFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                delete(GET_ANALYSIS, owner, repo, analysisId).withQuery(filter.toQueryParameters()),
                GitHubCodeScanningAnalysisDeletion.class);
    }

    /**
     * List codeql databases ({@code GET /repos/{owner}/{repo}/code-scanning/codeql/databases}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubCodeScanningCodeqlDatabase> listCodeqlDatabases(final String owner, final String repo)
            throws IOException {
        requireFlavor("code-scanning/list-codeql-databases", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(LIST_CODEQL_DATABASES, owner, repo), CODE_SCANNING_CODEQL_DATABASE_LIST_TYPE);
    }

    /**
     * Get codeql database ({@code GET /repos/{owner}/{repo}/code-scanning/codeql/databases/{language}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param language the language
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code language} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodeScanningCodeqlDatabase> getCodeqlDatabase(
            final String owner, final String repo, final String language) throws IOException {
        requireFlavor(OPERATION_CODE_SCANNING_GET_CODEQL_DATABASE, GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(language, PARAM_LANGUAGE);
        return caller.find(get(GET_CODEQL_DATABASE, owner, repo, language), GitHubCodeScanningCodeqlDatabase.class);
    }

    /**
     * Get codeql database zip ({@code GET /repos/{owner}/{repo}/code-scanning/codeql/databases/{language}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param language the language
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code language} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws GitHubNotFoundException if GitHub answers 404
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public long getCodeqlDatabaseZip(
            final String owner, final String repo, final String language, final OutputStream out) throws IOException {
        requireFlavor(OPERATION_CODE_SCANNING_GET_CODEQL_DATABASE, GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(language, PARAM_LANGUAGE);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_CODEQL_DATABASE, owner, repo, language).withHeader(PARAM_ACCEPT, "application/zip"), out);
    }

    /**
     * Get codeql database zip ({@code GET /repos/{owner}/{repo}/code-scanning/codeql/databases/{language}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param language the language
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code language} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws GitHubNotFoundException if GitHub answers 404
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Path getCodeqlDatabaseZip(final String owner, final String repo, final String language, final Path target)
            throws IOException {
        requireFlavor(OPERATION_CODE_SCANNING_GET_CODEQL_DATABASE, GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(language, PARAM_LANGUAGE);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_CODEQL_DATABASE, owner, repo, language).withHeader(PARAM_ACCEPT, "application/zip"), target);
    }

    /**
     * Delete codeql database ({@code DELETE /repos/{owner}/{repo}/code-scanning/codeql/databases/{language}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param language the language
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code language} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteCodeqlDatabase(final String owner, final String repo, final String language) throws IOException {
        requireFlavor("code-scanning/delete-codeql-database", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(language, PARAM_LANGUAGE);
        caller.send(delete(GET_CODEQL_DATABASE, owner, repo, language));
    }

    /**
     * Create variant analysis ({@code POST /repos/{owner}/{repo}/code-scanning/codeql/variant-analyses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodeScanningVariantAnalysis createVariantAnalysis(
            final String owner, final String repo, final GitHubCreateVariantAnalysisPayload payload)
            throws IOException {
        requireFlavor("code-scanning/create-variant-analysis", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_VARIANT_ANALYSIS, owner, repo), payload),
                GitHubCodeScanningVariantAnalysis.class);
    }

    /**
     * Get variant analysis ({@code GET
     * /repos/{owner}/{repo}/code-scanning/codeql/variant-analyses/{codeql_variant_analysis_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param codeqlVariantAnalysisId the codeql variant analysis id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodeScanningVariantAnalysis> getVariantAnalysis(
            final String owner, final String repo, final long codeqlVariantAnalysisId) throws IOException {
        requireFlavor("code-scanning/get-variant-analysis", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(GET_VARIANT_ANALYSIS, owner, repo, codeqlVariantAnalysisId),
                GitHubCodeScanningVariantAnalysis.class);
    }

    /**
     * Get variant analysis repo task ({@code GET
     * /repos/{owner}/{repo}/code-scanning/codeql/variant-analyses/{codeql_variant_analysis_id}/repos/{repo_owner}/{repo_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param codeqlVariantAnalysisId the codeql variant analysis id
     * @param repoOwner the repo owner
     * @param repoName the repo name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo}, {@code repoOwner} or {@code repoName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodeScanningVariantAnalysisRepoTask> getVariantAnalysisRepoTask(
            final String owner,
            final String repo,
            final long codeqlVariantAnalysisId,
            final String repoOwner,
            final String repoName)
            throws IOException {
        requireFlavor("code-scanning/get-variant-analysis-repo-task", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(repoOwner, "repoOwner");
        requireNotBlank(repoName, "repoName");
        return caller.find(
                get(GET_VARIANT_ANALYSIS_REPO_TASK, owner, repo, codeqlVariantAnalysisId, repoOwner, repoName),
                GitHubCodeScanningVariantAnalysisRepoTask.class);
    }

    /**
     * Get default setup ({@code GET /repos/{owner}/{repo}/code-scanning/default-setup}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCodeScanningDefaultSetup getDefaultSetup(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_DEFAULT_SETUP, owner, repo), GitHubCodeScanningDefaultSetup.class);
    }

    /**
     * Update default setup ({@code PATCH /repos/{owner}/{repo}/code-scanning/default-setup}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeScanningDefaultSetupUpdateResponse> updateDefaultSetup(
            final String owner, final String repo, final GitHubCodeScanningDefaultSetupUpdate payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetchOptional(
                caller.json(patch(GET_DEFAULT_SETUP, owner, repo), payload),
                GitHubCodeScanningDefaultSetupUpdateResponse.class);
    }

    /**
     * Upload sarif ({@code POST /repos/{owner}/{repo}/code-scanning/sarifs}).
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
    public GitHubCodeScanningSarifsReceipt uploadSarif(
            final String owner, final String repo, final GitHubUploadSarifPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(UPLOAD_SARIF, owner, repo), payload), GitHubCodeScanningSarifsReceipt.class);
    }

    /**
     * Get sarif ({@code GET /repos/{owner}/{repo}/code-scanning/sarifs/{sarif_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param sarifId the sarif id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code sarifId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeScanningSarifsStatus> getSarif(
            final String owner, final String repo, final String sarifId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(sarifId, "sarifId");
        return caller.find(get(GET_SARIF, owner, repo, sarifId), GitHubCodeScanningSarifsStatus.class);
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/code-scanning/alerts}).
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
    public GitHubPage<GitHubCodeScanningOrganizationAlertItems> listAlertsForEnterprise(final String enterprise)
            throws IOException {
        return listAlertsForEnterprise(
                enterprise, GitHubListAlertsForEnterpriseFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/code-scanning/alerts}).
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
    public GitHubPage<GitHubCodeScanningOrganizationAlertItems> listAlertsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listAlertsForEnterprise(enterprise, GitHubListAlertsForEnterpriseFilter.empty(), request);
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/code-scanning/alerts}).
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
    public GitHubPage<GitHubCodeScanningOrganizationAlertItems> listAlertsForEnterprise(
            final String enterprise, final GitHubListAlertsForEnterpriseFilter filter) throws IOException {
        return listAlertsForEnterprise(enterprise, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List alerts for enterprise ({@code GET /enterprises/{enterprise}/code-scanning/alerts}).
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
    public GitHubPage<GitHubCodeScanningOrganizationAlertItems> listAlertsForEnterprise(
            final String enterprise, final GitHubListAlertsForEnterpriseFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("code-scanning/list-alerts-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALERTS_FOR_ENTERPRISE,
                filter.toQueryParameters(),
                request,
                CODE_SCANNING_ORGANIZATION_ALERT_ITEMS_CURSOR_SPEC,
                enterprise);
    }
}
