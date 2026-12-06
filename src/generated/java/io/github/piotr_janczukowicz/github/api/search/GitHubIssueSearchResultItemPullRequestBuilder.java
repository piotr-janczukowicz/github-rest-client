package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssueSearchResultItemPullRequestBuilder {

    private Instant mergedAt;
    private String diffUrl;
    private String htmlUrl;
    private String patchUrl;
    private String url;

    private GitHubIssueSearchResultItemPullRequestBuilder() {}

    public static GitHubIssueSearchResultItemPullRequestBuilder builder() {
        return new GitHubIssueSearchResultItemPullRequestBuilder();
    }

    public static GitHubIssueSearchResultItemPullRequestBuilder builder(final GitHubIssueSearchResultItemPullRequest from) {
        return new GitHubIssueSearchResultItemPullRequestBuilder()
                .mergedAt(from.mergedAt())
                .diffUrl(from.diffUrl())
                .htmlUrl(from.htmlUrl())
                .patchUrl(from.patchUrl())
                .url(from.url());
    }

    public GitHubIssueSearchResultItemPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubIssueSearchResultItemPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubIssueSearchResultItemPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubIssueSearchResultItemPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubIssueSearchResultItemPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueSearchResultItemPullRequest build() {
        return new GitHubIssueSearchResultItemPullRequest(mergedAt, diffUrl, htmlUrl, patchUrl, url);
    }
}
