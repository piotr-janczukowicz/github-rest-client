package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewEventReviewLinksHtmlBuilder {

    private String href;

    private GitHubPullRequestReviewEventReviewLinksHtmlBuilder() {}

    public static GitHubPullRequestReviewEventReviewLinksHtmlBuilder builder() {
        return new GitHubPullRequestReviewEventReviewLinksHtmlBuilder();
    }

    public static GitHubPullRequestReviewEventReviewLinksHtmlBuilder builder(final GitHubPullRequestReviewEventReviewLinksHtml from) {
        return new GitHubPullRequestReviewEventReviewLinksHtmlBuilder()
                .href(from.href());
    }

    public GitHubPullRequestReviewEventReviewLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubPullRequestReviewEventReviewLinksHtml build() {
        return new GitHubPullRequestReviewEventReviewLinksHtml(href);
    }
}
