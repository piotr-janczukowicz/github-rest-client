package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewEventReviewLinksBuilder {

    private GitHubPullRequestReviewEventReviewLinksHtml html;
    private GitHubPullRequestReviewEventReviewLinksPullRequest pullRequest;

    private GitHubPullRequestReviewEventReviewLinksBuilder() {}

    public static GitHubPullRequestReviewEventReviewLinksBuilder builder() {
        return new GitHubPullRequestReviewEventReviewLinksBuilder();
    }

    public static GitHubPullRequestReviewEventReviewLinksBuilder builder(final GitHubPullRequestReviewEventReviewLinks from) {
        return new GitHubPullRequestReviewEventReviewLinksBuilder()
                .html(from.html())
                .pullRequest(from.pullRequest());
    }

    public GitHubPullRequestReviewEventReviewLinksBuilder html(final GitHubPullRequestReviewEventReviewLinksHtml html) {
        this.html = html;
        return this;
    }

    public GitHubPullRequestReviewEventReviewLinksBuilder pullRequest(final GitHubPullRequestReviewEventReviewLinksPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubPullRequestReviewEventReviewLinks build() {
        return new GitHubPullRequestReviewEventReviewLinks(html, pullRequest);
    }
}
