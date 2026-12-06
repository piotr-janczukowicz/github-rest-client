package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPullRequestStackDetailBuilder {

    private long id;
    private int number;
    private String nodeId;
    private String url;
    private GitHubPullRequestStackRefBase base;
    private boolean open;
    private Instant createdAt;
    private List<GitHubPullRequestStackPullRequest> pullRequests;

    private GitHubPullRequestStackDetailBuilder() {}

    public static GitHubPullRequestStackDetailBuilder builder() {
        return new GitHubPullRequestStackDetailBuilder();
    }

    public static GitHubPullRequestStackDetailBuilder builder(final GitHubPullRequestStackDetail from) {
        return new GitHubPullRequestStackDetailBuilder()
                .id(from.id())
                .number(from.number())
                .nodeId(from.nodeId())
                .url(from.url())
                .base(from.base())
                .open(from.open())
                .createdAt(from.createdAt())
                .pullRequests(from.pullRequests());
    }

    public GitHubPullRequestStackDetailBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestStackDetailBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestStackDetailBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestStackDetailBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestStackDetailBuilder base(final GitHubPullRequestStackRefBase base) {
        this.base = base;
        return this;
    }

    public GitHubPullRequestStackDetailBuilder open(final boolean open) {
        this.open = open;
        return this;
    }

    public GitHubPullRequestStackDetailBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestStackDetailBuilder pullRequests(final List<GitHubPullRequestStackPullRequest> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubPullRequestStackDetail build() {
        return new GitHubPullRequestStackDetail(id, number, nodeId, url, base, open, createdAt, pullRequests);
    }
}
