package io.github.piotr_janczukowicz.github.api.dependabot;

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

public final class GitHubDependabotAlertDismissalRequestsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_DISMISSAL_REQUESTS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/dismissal-requests/dependabot");
    private static final PathTemplate LIST_DISMISSAL_REQUESTS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/dismissal-requests/dependabot");
    private static final PathTemplate GET_DISMISSAL_REQUEST_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/dismissal-requests/dependabot/{alert_number}");
    private static final JsonType<List<GitHubDependabotDismissalRequest>> DEPENDABOT_DISMISSAL_REQUEST_LIST_TYPE =
            JsonTypes.listOf(GitHubDependabotDismissalRequest.class);
    private static final GitHubListSpec<GitHubDependabotDismissalRequest> DEPENDABOT_DISMISSAL_REQUEST_SPEC =
            GitHubListSpec.pages(DEPENDABOT_DISMISSAL_REQUEST_LIST_TYPE);

    public GitHubDependabotAlertDismissalRequestsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List dismissal requests for org ({@code GET /orgs/{org}/dismissal-requests/dependabot}).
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
    public GitHubPage<GitHubDependabotDismissalRequest> listDismissalRequestsForOrg(final String org)
            throws IOException {
        return listDismissalRequestsForOrg(
                org, GitHubListDismissalRequestsForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List dismissal requests for org ({@code GET /orgs/{org}/dismissal-requests/dependabot}).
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
    public GitHubPage<GitHubDependabotDismissalRequest> listDismissalRequestsForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return listDismissalRequestsForOrg(org, GitHubListDismissalRequestsForOrgFilter.empty(), request);
    }

    /**
     * List dismissal requests for org ({@code GET /orgs/{org}/dismissal-requests/dependabot}).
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
    public GitHubPage<GitHubDependabotDismissalRequest> listDismissalRequestsForOrg(
            final String org, final GitHubListDismissalRequestsForOrgFilter filter) throws IOException {
        return listDismissalRequestsForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List dismissal requests for org ({@code GET /orgs/{org}/dismissal-requests/dependabot}).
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
    public GitHubPage<GitHubDependabotDismissalRequest> listDismissalRequestsForOrg(
            final String org, final GitHubListDismissalRequestsForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("dependabot/list-dismissal-requests-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_DISMISSAL_REQUESTS_FOR_ORG,
                filter.toQueryParameters(),
                request,
                DEPENDABOT_DISMISSAL_REQUEST_SPEC,
                org);
    }

    /**
     * List dismissal requests for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/dependabot}).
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
    public GitHubPage<GitHubDependabotDismissalRequest> listDismissalRequestsForRepo(
            final String owner, final String repo) throws IOException {
        return listDismissalRequestsForRepo(
                owner, repo, GitHubListDismissalRequestsForRepoFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List dismissal requests for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/dependabot}).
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
    public GitHubPage<GitHubDependabotDismissalRequest> listDismissalRequestsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listDismissalRequestsForRepo(owner, repo, GitHubListDismissalRequestsForRepoFilter.empty(), request);
    }

    /**
     * List dismissal requests for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/dependabot}).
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
    public GitHubPage<GitHubDependabotDismissalRequest> listDismissalRequestsForRepo(
            final String owner, final String repo, final GitHubListDismissalRequestsForRepoFilter filter)
            throws IOException {
        return listDismissalRequestsForRepo(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List dismissal requests for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/dependabot}).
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
    public GitHubPage<GitHubDependabotDismissalRequest> listDismissalRequestsForRepo(
            final String owner,
            final String repo,
            final GitHubListDismissalRequestsForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("dependabot/list-dismissal-requests-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_DISMISSAL_REQUESTS_FOR_REPO,
                filter.toQueryParameters(),
                request,
                DEPENDABOT_DISMISSAL_REQUEST_SPEC,
                owner,
                repo);
    }

    /**
     * Get dismissal request for repo ({@code GET /repos/{owner}/{repo}/dismissal-requests/dependabot/{alert_number}}).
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
    public Optional<GitHubDependabotDismissalRequest> getDismissalRequestForRepo(
            final String owner, final String repo, final long alertNumber) throws IOException {
        requireFlavor("dependabot/get-dismissal-request-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(GET_DISMISSAL_REQUEST_FOR_REPO, owner, repo, alertNumber), GitHubDependabotDismissalRequest.class);
    }

    /**
     * Create dismissal request for repo ({@code POST
     * /repos/{owner}/{repo}/dismissal-requests/dependabot/{alert_number}}).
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
    public GitHubDependabotDismissalRequest createDismissalRequestForRepo(
            final String owner,
            final String repo,
            final long alertNumber,
            final GitHubCreateDismissalRequestPayload payload)
            throws IOException {
        requireFlavor("dependabot/create-dismissal-request-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(GET_DISMISSAL_REQUEST_FOR_REPO, owner, repo, alertNumber), payload),
                GitHubDependabotDismissalRequest.class);
    }

    /**
     * Review dismissal request for repo ({@code PATCH
     * /repos/{owner}/{repo}/dismissal-requests/dependabot/{alert_number}}).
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
    public GitHubReviewDismissalRequestResult reviewDismissalRequestForRepo(
            final String owner,
            final String repo,
            final long alertNumber,
            final GitHubReviewDismissalRequestPayload payload)
            throws IOException {
        requireFlavor("dependabot/review-dismissal-request-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_DISMISSAL_REQUEST_FOR_REPO, owner, repo, alertNumber), payload),
                GitHubReviewDismissalRequestResult.class);
    }

    /**
     * Cancel dismissal request for repo ({@code DELETE
     * /repos/{owner}/{repo}/dismissal-requests/dependabot/{alert_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param alertNumber the alert number
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void cancelDismissalRequestForRepo(final String owner, final String repo, final long alertNumber)
            throws IOException {
        requireFlavor("dependabot/cancel-dismissal-request-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_DISMISSAL_REQUEST_FOR_REPO, owner, repo, alertNumber));
    }
}
