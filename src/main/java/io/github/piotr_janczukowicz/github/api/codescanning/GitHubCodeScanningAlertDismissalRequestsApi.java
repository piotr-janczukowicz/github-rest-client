package io.github.piotr_janczukowicz.github.api.codescanning;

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

public final class GitHubCodeScanningAlertDismissalRequestsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_ORG_DISMISSAL_REQUESTS =
            PathTemplate.of("/orgs/{org}/dismissal-requests/code-scanning");
    private static final PathTemplate LIST_DISMISSAL_REQUESTS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/dismissal-requests/code-scanning");
    private static final PathTemplate GET_DISMISSAL_REQUEST_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/dismissal-requests/code-scanning/{alert_number}");
    private static final JsonType<List<GitHubCodeScanningAlertDismissalRequest>>
            CODE_SCANNING_ALERT_DISMISSAL_REQUEST_LIST_TYPE =
                    JsonTypes.listOf(GitHubCodeScanningAlertDismissalRequest.class);
    private static final GitHubListSpec<GitHubCodeScanningAlertDismissalRequest>
            CODE_SCANNING_ALERT_DISMISSAL_REQUEST_SPEC =
                    GitHubListSpec.pages(CODE_SCANNING_ALERT_DISMISSAL_REQUEST_LIST_TYPE);

    public GitHubCodeScanningAlertDismissalRequestsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org dismissal requests ({@code GET /orgs/{org}/dismissal-requests/code-scanning}).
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
    public GitHubPage<GitHubCodeScanningAlertDismissalRequest> listOrgDismissalRequests(final String org)
            throws IOException {
        return listOrgDismissalRequests(org, GitHubListOrgDismissalRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List org dismissal requests ({@code GET /orgs/{org}/dismissal-requests/code-scanning}).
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
    public GitHubPage<GitHubCodeScanningAlertDismissalRequest> listOrgDismissalRequests(
            final String org, final GitHubPageRequest request) throws IOException {
        return listOrgDismissalRequests(org, GitHubListOrgDismissalRequestsFilter.empty(), request);
    }

    /**
     * List org dismissal requests ({@code GET /orgs/{org}/dismissal-requests/code-scanning}).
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
    public GitHubPage<GitHubCodeScanningAlertDismissalRequest> listOrgDismissalRequests(
            final String org, final GitHubListOrgDismissalRequestsFilter filter) throws IOException {
        return listOrgDismissalRequests(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List org dismissal requests ({@code GET /orgs/{org}/dismissal-requests/code-scanning}).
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
    public GitHubPage<GitHubCodeScanningAlertDismissalRequest> listOrgDismissalRequests(
            final String org, final GitHubListOrgDismissalRequestsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("code-scanning/list-org-dismissal-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_ORG_DISMISSAL_REQUESTS,
                filter.toQueryParameters(),
                request,
                CODE_SCANNING_ALERT_DISMISSAL_REQUEST_SPEC,
                org);
    }

    /**
     * List dismissal requests for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/code-scanning}).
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
    public GitHubPage<GitHubCodeScanningAlertDismissalRequest> listDismissalRequestsForRepo(
            final String owner, final String repo) throws IOException {
        return listDismissalRequestsForRepo(
                owner, repo, GitHubListDismissalRequestsForRepoFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List dismissal requests for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/code-scanning}).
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
    public GitHubPage<GitHubCodeScanningAlertDismissalRequest> listDismissalRequestsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listDismissalRequestsForRepo(owner, repo, GitHubListDismissalRequestsForRepoFilter.empty(), request);
    }

    /**
     * List dismissal requests for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/code-scanning}).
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
    public GitHubPage<GitHubCodeScanningAlertDismissalRequest> listDismissalRequestsForRepo(
            final String owner, final String repo, final GitHubListDismissalRequestsForRepoFilter filter)
            throws IOException {
        return listDismissalRequestsForRepo(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List dismissal requests for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/code-scanning}).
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
    public GitHubPage<GitHubCodeScanningAlertDismissalRequest> listDismissalRequestsForRepo(
            final String owner,
            final String repo,
            final GitHubListDismissalRequestsForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("code-scanning/list-dismissal-requests-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_DISMISSAL_REQUESTS_FOR_REPO,
                filter.toQueryParameters(),
                request,
                CODE_SCANNING_ALERT_DISMISSAL_REQUEST_SPEC,
                owner,
                repo);
    }

    /**
     * Get dismissal request for repo ({@code GET
     * /repos/{owner}/{repo}/dismissal-requests/code-scanning/{alert_number}}).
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
    public Optional<GitHubCodeScanningAlertDismissalRequest> getDismissalRequestForRepo(
            final String owner, final String repo, final long alertNumber) throws IOException {
        requireFlavor("code-scanning/get-dismissal-request-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(GET_DISMISSAL_REQUEST_FOR_REPO, owner, repo, alertNumber),
                GitHubCodeScanningAlertDismissalRequest.class);
    }

    /**
     * Review dismissal request for repo ({@code PATCH
     * /repos/{owner}/{repo}/dismissal-requests/code-scanning/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void reviewDismissalRequestForRepo(
            final String owner,
            final String repo,
            final long alertNumber,
            final GitHubReviewDismissalRequestPayload payload)
            throws IOException {
        requireFlavor("code-scanning/review-dismissal-request-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        caller.send(caller.json(patch(GET_DISMISSAL_REQUEST_FOR_REPO, owner, repo, alertNumber), payload));
    }
}
