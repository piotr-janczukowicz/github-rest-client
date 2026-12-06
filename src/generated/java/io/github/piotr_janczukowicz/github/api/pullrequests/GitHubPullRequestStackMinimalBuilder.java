package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPullRequestStackMinimalBuilder {

    private long id;
    private int number;
    private String nodeId;
    private String url;
    private GitHubPullRequestStackRefBase base;
    private boolean open;
    private Instant createdAt;
    private List<GitHubPullRequestStackMinimalPullRequest> pullRequests;

    private GitHubPullRequestStackMinimalBuilder() {}

    public static GitHubPullRequestStackMinimalBuilder builder() {
        return new GitHubPullRequestStackMinimalBuilder();
    }

    public static GitHubPullRequestStackMinimalBuilder builder(final GitHubPullRequestStackMinimal from) {
        return new GitHubPullRequestStackMinimalBuilder()
                .id(from.id())
                .number(from.number())
                .nodeId(from.nodeId())
                .url(from.url())
                .base(from.base())
                .open(from.open())
                .createdAt(from.createdAt())
                .pullRequests(from.pullRequests());
    }

    public GitHubPullRequestStackMinimalBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestStackMinimalBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestStackMinimalBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestStackMinimalBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestStackMinimalBuilder base(final GitHubPullRequestStackRefBase base) {
        this.base = base;
        return this;
    }

    public GitHubPullRequestStackMinimalBuilder open(final boolean open) {
        this.open = open;
        return this;
    }

    public GitHubPullRequestStackMinimalBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestStackMinimalBuilder pullRequests(final List<GitHubPullRequestStackMinimalPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubPullRequestStackMinimal build() {
        return new GitHubPullRequestStackMinimal(id, number, nodeId, url, base, open, createdAt, pullRequests);
    }
}
