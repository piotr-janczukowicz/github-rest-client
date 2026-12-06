package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentLinksBuilder {

    private GitHubLink self;
    private GitHubLink html;
    private GitHubLink pullRequest;

    private GitHubPullRequestReviewCommentLinksBuilder() {}

    public static GitHubPullRequestReviewCommentLinksBuilder builder() {
        return new GitHubPullRequestReviewCommentLinksBuilder();
    }

    public static GitHubPullRequestReviewCommentLinksBuilder builder(final GitHubPullRequestReviewCommentLinks from) {
        return new GitHubPullRequestReviewCommentLinksBuilder()
                .self(from.self())
                .html(from.html())
                .pullRequest(from.pullRequest());
    }

    public GitHubPullRequestReviewCommentLinksBuilder self(final GitHubLink self) {
        this.self = self;
        return this;
    }

    public GitHubPullRequestReviewCommentLinksBuilder html(final GitHubLink html) {
        this.html = html;
        return this;
    }

    public GitHubPullRequestReviewCommentLinksBuilder pullRequest(final GitHubLink pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubPullRequestReviewCommentLinks build() {
        return new GitHubPullRequestReviewCommentLinks(self, html, pullRequest);
    }
}
