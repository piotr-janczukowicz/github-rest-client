package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder {

    private String href;

    private GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder() {}

    public static GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder builder() {
        return new GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder();
    }

    public static GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder builder(final GitHubPullRequestReviewCommentEventCommentLinksPullRequest from) {
        return new GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder()
                .href(from.href());
    }

    public GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentLinksPullRequest build() {
        return new GitHubPullRequestReviewCommentEventCommentLinksPullRequest(href);
    }
}
