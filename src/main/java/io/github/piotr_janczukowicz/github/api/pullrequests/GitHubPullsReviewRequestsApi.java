package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubPullsReviewRequestsApi extends GitHubResourceApi {
    private static final String GHES_VERSIONS_SINCE_3_23 = "3.23";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_REQUESTED_REVIEWERS =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/requested_reviewers");
    private static final PathTemplate REREQUEST_REVIEWERS =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/requested_reviewers/rerequest");

    public GitHubPullsReviewRequestsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List requested reviewers ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/requested_reviewers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReviewRequest listRequestedReviewers(
            final String owner, final String repo, final long pullNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(LIST_REQUESTED_REVIEWERS, owner, repo, pullNumber), GitHubPullRequestReviewRequest.class);
    }

    /**
     * Request reviewers ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/requested_reviewers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestSimple requestReviewers(
            final String owner, final String repo, final long pullNumber, final GitHubRequestReviewersPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REQUESTED_REVIEWERS, owner, repo, pullNumber), payload),
                GitHubPullRequestSimple.class);
    }

    /**
     * Request reviewers ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/requested_reviewers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestSimple requestReviewers(final String owner, final String repo, final long pullNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(LIST_REQUESTED_REVIEWERS, owner, repo, pullNumber), GitHubPullRequestSimple.class);
    }

    /**
     * Remove requested reviewers ({@code DELETE /repos/{owner}/{repo}/pulls/{pull_number}/requested_reviewers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestSimple removeRequestedReviewers(
            final String owner, final String repo, final long pullNumber, final GitHubRemoveReviewersPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(LIST_REQUESTED_REVIEWERS, owner, repo, pullNumber), payload),
                GitHubPullRequestSimple.class);
    }

    /**
     * Rerequest reviewers ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/requested_reviewers/rerequest}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPullRequestSimple rerequestReviewers(
            final String owner, final String repo, final long pullNumber, final GitHubRerequestReviewersPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(REREQUEST_REVIEWERS, owner, repo, pullNumber), payload),
                GitHubPullRequestSimple.class);
    }

    /**
     * Rerequest reviewers ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/requested_reviewers/rerequest}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPullRequestSimple rerequestReviewers(final String owner, final String repo, final long pullNumber)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(REREQUEST_REVIEWERS, owner, repo, pullNumber), GitHubPullRequestSimple.class);
    }
}
