package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestBranchUpdateResultBuilder {

    private String message;
    private String url;

    private GitHubPullRequestBranchUpdateResultBuilder() {}

    public static GitHubPullRequestBranchUpdateResultBuilder builder() {
        return new GitHubPullRequestBranchUpdateResultBuilder();
    }

    public static GitHubPullRequestBranchUpdateResultBuilder builder(final GitHubPullRequestBranchUpdateResult from) {
        return new GitHubPullRequestBranchUpdateResultBuilder()
                .message(from.message())
                .url(from.url());
    }

    public GitHubPullRequestBranchUpdateResultBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPullRequestBranchUpdateResultBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestBranchUpdateResult build() {
        return new GitHubPullRequestBranchUpdateResult(message, url);
    }
}
