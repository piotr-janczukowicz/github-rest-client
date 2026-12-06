package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder {

    private String href;

    private GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder() {}

    public static GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder builder() {
        return new GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder();
    }

    public static GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder builder(final GitHubPullRequestReviewCommentEventCommentLinksHtml from) {
        return new GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder()
                .href(from.href());
    }

    public GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentLinksHtml build() {
        return new GitHubPullRequestReviewCommentEventCommentLinksHtml(href);
    }
}
