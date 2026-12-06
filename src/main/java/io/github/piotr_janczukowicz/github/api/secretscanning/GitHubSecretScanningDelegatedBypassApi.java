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
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubSecretScanningDelegatedBypassApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ENTERPRISE_BYPASS_REQUESTS =
            PathTemplate.of("/enterprises/{enterprise}/bypass-requests/secret-scanning");
    private static final PathTemplate LIST_ORG_BYPASS_REQUESTS =
            PathTemplate.of("/orgs/{org}/bypass-requests/secret-scanning");
    private static final PathTemplate LIST_REPO_BYPASS_REQUESTS =
            PathTemplate.of("/repos/{owner}/{repo}/bypass-requests/secret-scanning");
    private static final PathTemplate GET_BYPASS_REQUEST =
            PathTemplate.of("/repos/{owner}/{repo}/bypass-requests/secret-scanning/{bypass_request_number}");
    private static final PathTemplate DISMISS_BYPASS_RESPONSE =
            PathTemplate.of("/repos/{owner}/{repo}/bypass-responses/secret-scanning/{bypass_response_id}");
    private static final JsonType<List<GitHubSecretScanningBypassRequest>> SECRET_SCANNING_BYPASS_REQUEST_LIST_TYPE =
            JsonTypes.listOf(GitHubSecretScanningBypassRequest.class);
    private static final GitHubListSpec<GitHubSecretScanningBypassRequest> SECRET_SCANNING_BYPASS_REQUEST_SPEC =
            GitHubListSpec.pages(SECRET_SCANNING_BYPASS_REQUEST_LIST_TYPE);

    public GitHubSecretScanningDelegatedBypassApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List enterprise bypass requests ({@code GET /enterprises/{enterprise}/bypass-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningBypassRequest> listEnterpriseBypassRequests(final String enterprise)
            throws IOException {
        return listEnterpriseBypassRequests(
                enterprise, GitHubListEnterpriseBypassRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List enterprise bypass requests ({@code GET /enterprises/{enterprise}/bypass-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningBypassRequest> listEnterpriseBypassRequests(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listEnterpriseBypassRequests(enterprise, GitHubListEnterpriseBypassRequestsFilter.empty(), request);
    }

    /**
     * List enterprise bypass requests ({@code GET /enterprises/{enterprise}/bypass-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningBypassRequest> listEnterpriseBypassRequests(
            final String enterprise, final GitHubListEnterpriseBypassRequestsFilter filter) throws IOException {
        return listEnterpriseBypassRequests(enterprise, filter, GitHubPageRequest.byPage());
    }

    /**
     * List enterprise bypass requests ({@code GET /enterprises/{enterprise}/bypass-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningBypassRequest> listEnterpriseBypassRequests(
            final String enterprise,
            final GitHubListEnterpriseBypassRequestsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("secret-scanning/list-enterprise-bypass-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ENTERPRISE_BYPASS_REQUESTS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_BYPASS_REQUEST_SPEC,
                enterprise);
    }

    /**
     * List org bypass requests ({@code GET /orgs/{org}/bypass-requests/secret-scanning}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSecretScanningBypassRequest> listOrgBypassRequests(final String org) throws IOException {
        return listOrgBypassRequests(org, GitHubListOrgBypassRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List org bypass requests ({@code GET /orgs/{org}/bypass-requests/secret-scanning}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSecretScanningBypassRequest> listOrgBypassRequests(
            final String org, final GitHubPageRequest request) throws IOException {
        return listOrgBypassRequests(org, GitHubListOrgBypassRequestsFilter.empty(), request);
    }

    /**
     * List org bypass requests ({@code GET /orgs/{org}/bypass-requests/secret-scanning}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSecretScanningBypassRequest> listOrgBypassRequests(
            final String org, final GitHubListOrgBypassRequestsFilter filter) throws IOException {
        return listOrgBypassRequests(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List org bypass requests ({@code GET /orgs/{org}/bypass-requests/secret-scanning}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSecretScanningBypassRequest> listOrgBypassRequests(
            final String org, final GitHubListOrgBypassRequestsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("secret-scanning/list-org-bypass-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ORG_BYPASS_REQUESTS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_BYPASS_REQUEST_SPEC,
                org);
    }

    /**
     * List repo bypass requests ({@code GET /repos/{owner}/{repo}/bypass-requests/secret-scanning}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSecretScanningBypassRequest> listRepoBypassRequests(final String owner, final String repo)
            throws IOException {
        return listRepoBypassRequests(
                owner, repo, GitHubListRepoBypassRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repo bypass requests ({@code GET /repos/{owner}/{repo}/bypass-requests/secret-scanning}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSecretScanningBypassRequest> listRepoBypassRequests(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listRepoBypassRequests(owner, repo, GitHubListRepoBypassRequestsFilter.empty(), request);
    }

    /**
     * List repo bypass requests ({@code GET /repos/{owner}/{repo}/bypass-requests/secret-scanning}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSecretScanningBypassRequest> listRepoBypassRequests(
            final String owner, final String repo, final GitHubListRepoBypassRequestsFilter filter) throws IOException {
        return listRepoBypassRequests(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List repo bypass requests ({@code GET /repos/{owner}/{repo}/bypass-requests/secret-scanning}).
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
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSecretScanningBypassRequest> listRepoBypassRequests(
            final String owner,
            final String repo,
            final GitHubListRepoBypassRequestsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("secret-scanning/list-repo-bypass-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPO_BYPASS_REQUESTS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_BYPASS_REQUEST_SPEC,
                owner,
                repo);
    }

    /**
     * Get bypass request ({@code GET /repos/{owner}/{repo}/bypass-requests/secret-scanning/{bypass_request_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param bypassRequestNumber the bypass request number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubSecretScanningBypassRequest> getBypassRequest(
            final String owner, final String repo, final long bypassRequestNumber) throws IOException {
        requireFlavor("secret-scanning/get-bypass-request", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(GET_BYPASS_REQUEST, owner, repo, bypassRequestNumber), GitHubSecretScanningBypassRequest.class);
    }

    /**
     * Review bypass request ({@code PATCH
     * /repos/{owner}/{repo}/bypass-requests/secret-scanning/{bypass_request_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param bypassRequestNumber the bypass request number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubReviewBypassRequestResult reviewBypassRequest(
            final String owner,
            final String repo,
            final long bypassRequestNumber,
            final GitHubReviewBypassRequestPayload payload)
            throws IOException {
        requireFlavor("secret-scanning/review-bypass-request", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_BYPASS_REQUEST, owner, repo, bypassRequestNumber), payload),
                GitHubReviewBypassRequestResult.class);
    }

    /**
     * Dismiss bypass response ({@code DELETE
     * /repos/{owner}/{repo}/bypass-responses/secret-scanning/{bypass_response_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param bypassResponseId the bypass response id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void dismissBypassResponse(final String owner, final String repo, final long bypassResponseId)
            throws IOException {
        requireFlavor("secret-scanning/dismiss-bypass-response", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DISMISS_BYPASS_RESPONSE, owner, repo, bypassResponseId));
    }
}
