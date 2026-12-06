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

public final class GitHubSecretScanningAlertDismissalRequestsApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ENTERPRISE_DISMISSAL_REQUESTS =
            PathTemplate.of("/enterprises/{enterprise}/dismissal-requests/secret-scanning");
    private static final PathTemplate LIST_ORG_DISMISSAL_REQUESTS =
            PathTemplate.of("/orgs/{org}/dismissal-requests/secret-scanning");
    private static final PathTemplate LIST_REPO_DISMISSAL_REQUESTS =
            PathTemplate.of("/repos/{owner}/{repo}/dismissal-requests/secret-scanning");
    private static final PathTemplate GET_DISMISSAL_REQUEST =
            PathTemplate.of("/repos/{owner}/{repo}/dismissal-requests/secret-scanning/{alert_number}");
    private static final JsonType<List<GitHubSecretScanningDismissalRequest>>
            SECRET_SCANNING_DISMISSAL_REQUEST_LIST_TYPE = JsonTypes.listOf(GitHubSecretScanningDismissalRequest.class);
    private static final GitHubListSpec<GitHubSecretScanningDismissalRequest> SECRET_SCANNING_DISMISSAL_REQUEST_SPEC =
            GitHubListSpec.pages(SECRET_SCANNING_DISMISSAL_REQUEST_LIST_TYPE);

    public GitHubSecretScanningAlertDismissalRequestsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List enterprise dismissal requests ({@code GET /enterprises/{enterprise}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listEnterpriseDismissalRequests(final String enterprise)
            throws IOException {
        return listEnterpriseDismissalRequests(
                enterprise, GitHubListEnterpriseDismissalRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List enterprise dismissal requests ({@code GET /enterprises/{enterprise}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listEnterpriseDismissalRequests(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listEnterpriseDismissalRequests(
                enterprise, GitHubListEnterpriseDismissalRequestsFilter.empty(), request);
    }

    /**
     * List enterprise dismissal requests ({@code GET /enterprises/{enterprise}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listEnterpriseDismissalRequests(
            final String enterprise, final GitHubListEnterpriseDismissalRequestsFilter filter) throws IOException {
        return listEnterpriseDismissalRequests(enterprise, filter, GitHubPageRequest.byPage());
    }

    /**
     * List enterprise dismissal requests ({@code GET /enterprises/{enterprise}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listEnterpriseDismissalRequests(
            final String enterprise,
            final GitHubListEnterpriseDismissalRequestsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("secret-scanning/list-enterprise-dismissal-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ENTERPRISE_DISMISSAL_REQUESTS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_DISMISSAL_REQUEST_SPEC,
                enterprise);
    }

    /**
     * List org dismissal requests ({@code GET /orgs/{org}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listOrgDismissalRequests(final String org)
            throws IOException {
        return listOrgDismissalRequests(org, GitHubListOrgDismissalRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List org dismissal requests ({@code GET /orgs/{org}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listOrgDismissalRequests(
            final String org, final GitHubPageRequest request) throws IOException {
        return listOrgDismissalRequests(org, GitHubListOrgDismissalRequestsFilter.empty(), request);
    }

    /**
     * List org dismissal requests ({@code GET /orgs/{org}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listOrgDismissalRequests(
            final String org, final GitHubListOrgDismissalRequestsFilter filter) throws IOException {
        return listOrgDismissalRequests(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List org dismissal requests ({@code GET /orgs/{org}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listOrgDismissalRequests(
            final String org, final GitHubListOrgDismissalRequestsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("secret-scanning/list-org-dismissal-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ORG_DISMISSAL_REQUESTS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_DISMISSAL_REQUEST_SPEC,
                org);
    }

    /**
     * List repo dismissal requests ({@code GET /repos/{owner}/{repo}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listRepoDismissalRequests(
            final String owner, final String repo) throws IOException {
        return listRepoDismissalRequests(
                owner, repo, GitHubListRepoDismissalRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repo dismissal requests ({@code GET /repos/{owner}/{repo}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listRepoDismissalRequests(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listRepoDismissalRequests(owner, repo, GitHubListRepoDismissalRequestsFilter.empty(), request);
    }

    /**
     * List repo dismissal requests ({@code GET /repos/{owner}/{repo}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listRepoDismissalRequests(
            final String owner, final String repo, final GitHubListRepoDismissalRequestsFilter filter)
            throws IOException {
        return listRepoDismissalRequests(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List repo dismissal requests ({@code GET /repos/{owner}/{repo}/dismissal-requests/secret-scanning}).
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
    public GitHubPage<GitHubSecretScanningDismissalRequest> listRepoDismissalRequests(
            final String owner,
            final String repo,
            final GitHubListRepoDismissalRequestsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("secret-scanning/list-repo-dismissal-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPO_DISMISSAL_REQUESTS,
                filter.toQueryParameters(),
                request,
                SECRET_SCANNING_DISMISSAL_REQUEST_SPEC,
                owner,
                repo);
    }

    /**
     * Get dismissal request ({@code GET /repos/{owner}/{repo}/dismissal-requests/secret-scanning/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubSecretScanningDismissalRequest> getDismissalRequest(
            final String owner, final String repo, final long alertNumber) throws IOException {
        requireFlavor("secret-scanning/get-dismissal-request", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(GET_DISMISSAL_REQUEST, owner, repo, alertNumber), GitHubSecretScanningDismissalRequest.class);
    }

    /**
     * Review dismissal request ({@code PATCH /repos/{owner}/{repo}/dismissal-requests/secret-scanning/{alert_number}}).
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
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubReviewDismissalRequestResult reviewDismissalRequest(
            final String owner,
            final String repo,
            final long alertNumber,
            final GitHubReviewDismissalRequestPayload payload)
            throws IOException {
        requireFlavor("secret-scanning/review-dismissal-request", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_DISMISSAL_REQUEST, owner, repo, alertNumber), payload),
                GitHubReviewDismissalRequestResult.class);
    }
}
