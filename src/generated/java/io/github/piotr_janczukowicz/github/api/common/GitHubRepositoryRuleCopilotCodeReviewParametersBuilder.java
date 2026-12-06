package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCopilotCodeReviewParametersBuilder {

    private Boolean reviewDraftPullRequests;
    private Boolean reviewOnPush;

    private GitHubRepositoryRuleCopilotCodeReviewParametersBuilder() {}

    public static GitHubRepositoryRuleCopilotCodeReviewParametersBuilder builder() {
        return new GitHubRepositoryRuleCopilotCodeReviewParametersBuilder();
    }

    public static GitHubRepositoryRuleCopilotCodeReviewParametersBuilder builder(final GitHubRepositoryRuleCopilotCodeReviewParameters from) {
        return new GitHubRepositoryRuleCopilotCodeReviewParametersBuilder()
                .reviewDraftPullRequests(from.reviewDraftPullRequests())
                .reviewOnPush(from.reviewOnPush());
    }

    public GitHubRepositoryRuleCopilotCodeReviewParametersBuilder reviewDraftPullRequests(final Boolean reviewDraftPullRequests) {
        this.reviewDraftPullRequests = reviewDraftPullRequests;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReviewParametersBuilder reviewOnPush(final Boolean reviewOnPush) {
        this.reviewOnPush = reviewOnPush;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReviewParameters build() {
        return new GitHubRepositoryRuleCopilotCodeReviewParameters(reviewDraftPullRequests, reviewOnPush);
    }
}
