package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubLink;

@Generated
public final class GitHubPullRequestReviewLinksBuilder {

    private GitHubLink html;
    private GitHubLink pullRequest;

    private GitHubPullRequestReviewLinksBuilder() {}

    public static GitHubPullRequestReviewLinksBuilder builder() {
        return new GitHubPullRequestReviewLinksBuilder();
    }

    public static GitHubPullRequestReviewLinksBuilder builder(final GitHubPullRequestReviewLinks from) {
        return new GitHubPullRequestReviewLinksBuilder()
                .html(from.html())
                .pullRequest(from.pullRequest());
    }

    public GitHubPullRequestReviewLinksBuilder html(final GitHubLink html) {
        this.html = html;
        return this;
    }

    public GitHubPullRequestReviewLinksBuilder pullRequest(final GitHubLink pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubPullRequestReviewLinks build() {
        return new GitHubPullRequestReviewLinks(html, pullRequest);
    }
}
