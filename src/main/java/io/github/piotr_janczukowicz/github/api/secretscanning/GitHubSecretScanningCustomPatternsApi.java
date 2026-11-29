package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubSecretScanningCustomPatternsApi extends GitHubResourceApi {
    private static final String GHES_VERSIONS_SINCE_3_23 = "3.23";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ORG_CUSTOM_PATTERNS =
            PathTemplate.of("/orgs/{org}/secret-scanning/custom-patterns");
    private static final PathTemplate UPDATE_ORG_CUSTOM_PATTERN =
            PathTemplate.of("/orgs/{org}/secret-scanning/custom-patterns/{pattern_id}");
    private static final PathTemplate LIST_REPO_CUSTOM_PATTERNS =
            PathTemplate.of("/repos/{owner}/{repo}/secret-scanning/custom-patterns");
    private static final PathTemplate UPDATE_REPO_CUSTOM_PATTERN =
            PathTemplate.of("/repos/{owner}/{repo}/secret-scanning/custom-patterns/{pattern_id}");
    private static final PathTemplate LIST_ENTERPRISE_CUSTOM_PATTERNS =
            PathTemplate.of("/enterprises/{enterprise}/secret-scanning/custom-patterns");
    private static final PathTemplate UPDATE_ENTERPRISE_CUSTOM_PATTERN =
            PathTemplate.of("/enterprises/{enterprise}/secret-scanning/custom-patterns/{pattern_id}");
    private static final JsonType<List<GitHubSecretScanningCustomPatternWithDryRun>>
            SECRET_SCANNING_CUSTOM_PATTERN_WITH_DRY_RUN_LIST_TYPE =
                    JsonTypes.listOf(GitHubSecretScanningCustomPatternWithDryRun.class);
    private static final GitHubListSpec<GitHubSecretScanningCustomPatternWithDryRun>
            SECRET_SCANNING_CUSTOM_PATTERN_WITH_DRY_RUN_CURSOR_SPEC = GitHubListSpec.array(
                    GitHubPageRequestKindValidators.CURSOR, SECRET_SCANNING_CUSTOM_PATTERN_WITH_DRY_RUN_LIST_TYPE);

    public GitHubSecretScanningCustomPatternsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org custom patterns ({@code GET /orgs/{org}/secret-scanning/custom-patterns}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listOrgCustomPatterns(final String org)
            throws IOException {
        return listOrgCustomPatterns(
                org, GitHubListSecretScanningCustomPatternsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List org custom patterns ({@code GET /orgs/{org}/secret-scanning/custom-patterns}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listOrgCustomPatterns(
            final String org, final GitHubPageRequest request) throws IOException {
        return listOrgCustomPatterns(org, GitHubListSecretScanningCustomPatternsFilter.empty(), request);
    }

    /**
     * List org custom patterns ({@code GET /orgs/{org}/secret-scanning/custom-patterns}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listOrgCustomPatterns(
            final String org, final GitHubListSecretScanningCustomPatternsFilter filter) throws IOException {
        return listOrgCustomPatterns(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List org custom patterns ({@code GET /orgs/{org}/secret-scanning/custom-patterns}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listOrgCustomPatterns(
            final String org,
            final GitHubListSecretScanningCustomPatternsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_ORG_CUSTOM_PATTERNS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_CUSTOM_PATTERN_WITH_DRY_RUN_CURSOR_SPEC,
                org);
    }

    /**
     * Bulk create org custom patterns ({@code POST /orgs/{org}/secret-scanning/custom-patterns}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubBulkCreateSecretScanningCustomPatternsResult bulkCreateOrgCustomPatterns(
            final String org, final GitHubBulkCreateSecretScanningCustomPatternsPayload payload) throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_ORG_CUSTOM_PATTERNS, org), payload),
                GitHubBulkCreateSecretScanningCustomPatternsResult.class);
    }

    /**
     * Bulk delete org custom patterns ({@code DELETE /orgs/{org}/secret-scanning/custom-patterns}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public void bulkDeleteOrgCustomPatterns(
            final String org, final GitHubBulkDeleteSecretScanningCustomPatternsPayload payload) throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(LIST_ORG_CUSTOM_PATTERNS, org), payload));
    }

    /**
     * Update org custom pattern ({@code PATCH /orgs/{org}/secret-scanning/custom-patterns/{pattern_id}}).
     *
     * @param org the org
     * @param patternId the pattern_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubSecretScanningCustomPattern updateOrgCustomPattern(
            final String org, final long patternId, final GitHubUpdateSecretScanningCustomPatternPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(UPDATE_ORG_CUSTOM_PATTERN, org, patternId), payload),
                GitHubSecretScanningCustomPattern.class);
    }

    /**
     * List repo custom patterns ({@code GET /repos/{owner}/{repo}/secret-scanning/custom-patterns}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listRepoCustomPatterns(
            final String owner, final String repo) throws IOException {
        return listRepoCustomPatterns(
                owner, repo, GitHubListSecretScanningCustomPatternsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List repo custom patterns ({@code GET /repos/{owner}/{repo}/secret-scanning/custom-patterns}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listRepoCustomPatterns(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listRepoCustomPatterns(owner, repo, GitHubListSecretScanningCustomPatternsFilter.empty(), request);
    }

    /**
     * List repo custom patterns ({@code GET /repos/{owner}/{repo}/secret-scanning/custom-patterns}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listRepoCustomPatterns(
            final String owner, final String repo, final GitHubListSecretScanningCustomPatternsFilter filter)
            throws IOException {
        return listRepoCustomPatterns(owner, repo, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List repo custom patterns ({@code GET /repos/{owner}/{repo}/secret-scanning/custom-patterns}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listRepoCustomPatterns(
            final String owner,
            final String repo,
            final GitHubListSecretScanningCustomPatternsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_REPO_CUSTOM_PATTERNS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_CUSTOM_PATTERN_WITH_DRY_RUN_CURSOR_SPEC,
                owner,
                repo);
    }

    /**
     * Bulk create repo custom patterns ({@code POST /repos/{owner}/{repo}/secret-scanning/custom-patterns}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubBulkCreateSecretScanningCustomPatternsResult bulkCreateRepoCustomPatterns(
            final String owner, final String repo, final GitHubBulkCreateSecretScanningCustomPatternsPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPO_CUSTOM_PATTERNS, owner, repo), payload),
                GitHubBulkCreateSecretScanningCustomPatternsResult.class);
    }

    /**
     * Bulk delete repo custom patterns ({@code DELETE /repos/{owner}/{repo}/secret-scanning/custom-patterns}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public void bulkDeleteRepoCustomPatterns(
            final String owner, final String repo, final GitHubBulkDeleteSecretScanningCustomPatternsPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(LIST_REPO_CUSTOM_PATTERNS, owner, repo), payload));
    }

    /**
     * Update repo custom pattern ({@code PATCH /repos/{owner}/{repo}/secret-scanning/custom-patterns/{pattern_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param patternId the pattern_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubSecretScanningCustomPattern updateRepoCustomPattern(
            final String owner,
            final String repo,
            final long patternId,
            final GitHubUpdateSecretScanningCustomPatternPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(UPDATE_REPO_CUSTOM_PATTERN, owner, repo, patternId), payload),
                GitHubSecretScanningCustomPattern.class);
    }

    /**
     * List enterprise custom patterns ({@code GET /enterprises/{enterprise}/secret-scanning/custom-patterns}).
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
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listEnterpriseCustomPatterns(final String enterprise)
            throws IOException {
        return listEnterpriseCustomPatterns(
                enterprise, GitHubListEnterpriseCustomPatternsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List enterprise custom patterns ({@code GET /enterprises/{enterprise}/secret-scanning/custom-patterns}).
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
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listEnterpriseCustomPatterns(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listEnterpriseCustomPatterns(enterprise, GitHubListEnterpriseCustomPatternsFilter.empty(), request);
    }

    /**
     * List enterprise custom patterns ({@code GET /enterprises/{enterprise}/secret-scanning/custom-patterns}).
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
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listEnterpriseCustomPatterns(
            final String enterprise, final GitHubListEnterpriseCustomPatternsFilter filter) throws IOException {
        return listEnterpriseCustomPatterns(enterprise, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List enterprise custom patterns ({@code GET /enterprises/{enterprise}/secret-scanning/custom-patterns}).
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
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> listEnterpriseCustomPatterns(
            final String enterprise,
            final GitHubListEnterpriseCustomPatternsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_ENTERPRISE_CUSTOM_PATTERNS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_CUSTOM_PATTERN_WITH_DRY_RUN_CURSOR_SPEC,
                enterprise);
    }

    /**
     * Bulk create enterprise custom patterns ({@code POST /enterprises/{enterprise}/secret-scanning/custom-patterns}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubBulkCreateEnterpriseCustomPatternsResult bulkCreateEnterpriseCustomPatterns(
            final String enterprise, final GitHubBulkCreateEnterpriseCustomPatternsPayload payload) throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_ENTERPRISE_CUSTOM_PATTERNS, enterprise), payload),
                GitHubBulkCreateEnterpriseCustomPatternsResult.class);
    }

    /**
     * Bulk delete enterprise custom patterns ({@code DELETE
     * /enterprises/{enterprise}/secret-scanning/custom-patterns}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public void bulkDeleteEnterpriseCustomPatterns(
            final String enterprise, final GitHubBulkDeleteEnterpriseCustomPatternsPayload payload) throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(LIST_ENTERPRISE_CUSTOM_PATTERNS, enterprise), payload));
    }

    /**
     * Update enterprise custom pattern ({@code PATCH
     * /enterprises/{enterprise}/secret-scanning/custom-patterns/{pattern_id}}).
     *
     * @param enterprise the enterprise
     * @param patternId the pattern_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubSecretScanningCustomPattern updateEnterpriseCustomPattern(
            final String enterprise, final long patternId, final GitHubUpdateSecretScanningCustomPatternPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(UPDATE_ENTERPRISE_CUSTOM_PATTERN, enterprise, patternId), payload),
                GitHubSecretScanningCustomPattern.class);
    }
}
