package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssuePullRequestBuilder {

    private Instant mergedAt;
    private String diffUrl;
    private String htmlUrl;
    private String patchUrl;
    private String url;

    private GitHubIssuePullRequestBuilder() {}

    public static GitHubIssuePullRequestBuilder builder() {
        return new GitHubIssuePullRequestBuilder();
    }

    public static GitHubIssuePullRequestBuilder builder(final GitHubIssuePullRequest from) {
        return new GitHubIssuePullRequestBuilder()
                .mergedAt(from.mergedAt())
                .diffUrl(from.diffUrl())
                .htmlUrl(from.htmlUrl())
                .patchUrl(from.patchUrl())
                .url(from.url());
    }

    public GitHubIssuePullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubIssuePullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubIssuePullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubIssuePullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubIssuePullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssuePullRequest build() {
        return new GitHubIssuePullRequest(mergedAt, diffUrl, htmlUrl, patchUrl, url);
    }
}
