package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubPullRequestsCopilotCodeReviewApi extends GitHubResourceApi {
    private static final PathTemplate REQUEST_COPILOT_CODE_REVIEW =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/copilot-code-review");

    public GitHubPullRequestsCopilotCodeReviewApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Request copilot code review ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/copilot-code-review}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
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
    public GitHubCopilotCodeReviewRequest requestCopilotCodeReview(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubRequestCopilotCodeReviewPayload payload)
            throws IOException {
        requireFlavor("pulls/request-copilot-code-review", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(REQUEST_COPILOT_CODE_REVIEW, owner, repo, pullNumber), payload),
                GitHubCopilotCodeReviewRequest.class);
    }

    /**
     * Request copilot code review ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/copilot-code-review}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotCodeReviewRequest requestCopilotCodeReview(
            final String owner, final String repo, final long pullNumber) throws IOException {
        requireFlavor("pulls/request-copilot-code-review", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(
                post(REQUEST_COPILOT_CODE_REVIEW, owner, repo, pullNumber), GitHubCopilotCodeReviewRequest.class);
    }
}
