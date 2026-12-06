package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder {

    private String href;

    private GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder() {}

    public static GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder builder() {
        return new GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder();
    }

    public static GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder builder(final GitHubPullRequestReviewCommentEventCommentLinksSelf from) {
        return new GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder()
                .href(from.href());
    }

    public GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentLinksSelf build() {
        return new GitHubPullRequestReviewCommentEventCommentLinksSelf(href);
    }
}
