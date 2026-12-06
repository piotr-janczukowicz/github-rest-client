package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentEventCommentLinksBuilder {

    private GitHubPullRequestReviewCommentEventCommentLinksHtml html;
    private GitHubPullRequestReviewCommentEventCommentLinksPullRequest pullRequest;
    private GitHubPullRequestReviewCommentEventCommentLinksSelf self;

    private GitHubPullRequestReviewCommentEventCommentLinksBuilder() {}

    public static GitHubPullRequestReviewCommentEventCommentLinksBuilder builder() {
        return new GitHubPullRequestReviewCommentEventCommentLinksBuilder();
    }

    public static GitHubPullRequestReviewCommentEventCommentLinksBuilder builder(final GitHubPullRequestReviewCommentEventCommentLinks from) {
        return new GitHubPullRequestReviewCommentEventCommentLinksBuilder()
                .html(from.html())
                .pullRequest(from.pullRequest())
                .self(from.self());
    }

    public GitHubPullRequestReviewCommentEventCommentLinksBuilder html(final GitHubPullRequestReviewCommentEventCommentLinksHtml html) {
        this.html = html;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentLinksBuilder pullRequest(final GitHubPullRequestReviewCommentEventCommentLinksPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentLinksBuilder self(final GitHubPullRequestReviewCommentEventCommentLinksSelf self) {
        this.self = self;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentLinks build() {
        return new GitHubPullRequestReviewCommentEventCommentLinks(html, pullRequest, self);
    }
}
