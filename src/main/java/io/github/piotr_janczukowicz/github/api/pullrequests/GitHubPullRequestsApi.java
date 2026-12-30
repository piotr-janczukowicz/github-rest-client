package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubPullRequestsApi {

    private final LazyValue<GitHubPullRequestApi> pullRequest;
    private final LazyValue<GitHubPullRequestsAgentMergeApi> agentMerge;
    private final LazyValue<GitHubPullRequestsArtifactsApi> artifacts;
    private final LazyValue<GitHubPullRequestsCommentsApi> comments;
    private final LazyValue<GitHubPullRequestsCopilotCodeReviewApi> copilotCodeReview;
    private final LazyValue<GitHubPullRequestsReviewRequestsApi> reviewRequests;
    private final LazyValue<GitHubPullRequestsReviewsApi> reviews;
    private final LazyValue<GitHubPullRequestsStacksApi> stacks;

    public GitHubPullRequestsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.pullRequest = new LazyValue<>(() -> new GitHubPullRequestApi(caller));
        this.agentMerge = new LazyValue<>(() -> new GitHubPullRequestsAgentMergeApi(caller));
        this.artifacts = new LazyValue<>(() -> new GitHubPullRequestsArtifactsApi(caller));
        this.comments = new LazyValue<>(() -> new GitHubPullRequestsCommentsApi(caller));
        this.copilotCodeReview = new LazyValue<>(() -> new GitHubPullRequestsCopilotCodeReviewApi(caller));
        this.reviewRequests = new LazyValue<>(() -> new GitHubPullRequestsReviewRequestsApi(caller));
        this.reviews = new LazyValue<>(() -> new GitHubPullRequestsReviewsApi(caller));
        this.stacks = new LazyValue<>(() -> new GitHubPullRequestsStacksApi(caller));
    }

    public GitHubPullRequestApi pullRequest() {
        return pullRequest.get();
    }

    public GitHubPullRequestsAgentMergeApi agentMerge() {
        return agentMerge.get();
    }

    public GitHubPullRequestsArtifactsApi artifacts() {
        return artifacts.get();
    }

    public GitHubPullRequestsCommentsApi comments() {
        return comments.get();
    }

    public GitHubPullRequestsCopilotCodeReviewApi copilotCodeReview() {
        return copilotCodeReview.get();
    }

    public GitHubPullRequestsReviewRequestsApi reviewRequests() {
        return reviewRequests.get();
    }

    public GitHubPullRequestsReviewsApi reviews() {
        return reviews.get();
    }

    public GitHubPullRequestsStacksApi stacks() {
        return stacks.get();
    }
}
