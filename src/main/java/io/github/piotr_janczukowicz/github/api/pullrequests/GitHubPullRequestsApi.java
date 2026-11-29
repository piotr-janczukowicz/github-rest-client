package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubPullRequestsApi {

    private final LazyValue<GitHubPullRequestApi> pullRequest;
    private final LazyValue<GitHubPullsAgentMergeApi> agentMerge;
    private final LazyValue<GitHubPullsCommentsApi> comments;
    private final LazyValue<GitHubPullsCopilotCodeReviewApi> copilotCodeReview;
    private final LazyValue<GitHubPullsReviewRequestsApi> reviewRequests;
    private final LazyValue<GitHubPullsReviewsApi> reviews;
    private final LazyValue<GitHubPullsStacksApi> stacks;

    public GitHubPullRequestsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.pullRequest = new LazyValue<>(() -> new GitHubPullRequestApi(caller));
        this.agentMerge = new LazyValue<>(() -> new GitHubPullsAgentMergeApi(caller));
        this.comments = new LazyValue<>(() -> new GitHubPullsCommentsApi(caller));
        this.copilotCodeReview = new LazyValue<>(() -> new GitHubPullsCopilotCodeReviewApi(caller));
        this.reviewRequests = new LazyValue<>(() -> new GitHubPullsReviewRequestsApi(caller));
        this.reviews = new LazyValue<>(() -> new GitHubPullsReviewsApi(caller));
        this.stacks = new LazyValue<>(() -> new GitHubPullsStacksApi(caller));
    }

    public GitHubPullRequestApi pullRequest() {
        return pullRequest.get();
    }

    public GitHubPullsAgentMergeApi agentMerge() {
        return agentMerge.get();
    }

    public GitHubPullsCommentsApi comments() {
        return comments.get();
    }

    public GitHubPullsCopilotCodeReviewApi copilotCodeReview() {
        return copilotCodeReview.get();
    }

    public GitHubPullsReviewRequestsApi reviewRequests() {
        return reviewRequests.get();
    }

    public GitHubPullsReviewsApi reviews() {
        return reviews.get();
    }

    public GitHubPullsStacksApi stacks() {
        return stacks.get();
    }
}
