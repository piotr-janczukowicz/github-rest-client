package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewEventReviewLinksPullRequestBuilder {

    private String href;

    private GitHubPullRequestReviewEventReviewLinksPullRequestBuilder() {}

    public static GitHubPullRequestReviewEventReviewLinksPullRequestBuilder builder() {
        return new GitHubPullRequestReviewEventReviewLinksPullRequestBuilder();
    }

    public static GitHubPullRequestReviewEventReviewLinksPullRequestBuilder builder(final GitHubPullRequestReviewEventReviewLinksPullRequest from) {
        return new GitHubPullRequestReviewEventReviewLinksPullRequestBuilder()
                .href(from.href());
    }

    public GitHubPullRequestReviewEventReviewLinksPullRequestBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubPullRequestReviewEventReviewLinksPullRequest build() {
        return new GitHubPullRequestReviewEventReviewLinksPullRequest(href);
    }
}
