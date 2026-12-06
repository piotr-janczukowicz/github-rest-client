package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubCommitStatusBuilder {

    private String url;
    private String avatarUrl;
    private long id;
    private String nodeId;
    private GitHubCommitStatusState state;
    private String description;
    private String targetUrl;
    private String context;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubSimpleUser creator;

    private GitHubCommitStatusBuilder() {}

    public static GitHubCommitStatusBuilder builder() {
        return new GitHubCommitStatusBuilder();
    }

    public static GitHubCommitStatusBuilder builder(final GitHubCommitStatus from) {
        return new GitHubCommitStatusBuilder()
                .url(from.url())
                .avatarUrl(from.avatarUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .state(from.state())
                .description(from.description())
                .targetUrl(from.targetUrl())
                .context(from.context())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .creator(from.creator());
    }

    public GitHubCommitStatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitStatusBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubCommitStatusBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCommitStatusBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCommitStatusBuilder state(final GitHubCommitStatusState state) {
        this.state = state;
        return this;
    }

    public GitHubCommitStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCommitStatusBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitHubCommitStatusBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubCommitStatusBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCommitStatusBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCommitStatusBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubCommitStatus build() {
        return new GitHubCommitStatus(url, avatarUrl, id, nodeId, state, description, targetUrl, context, createdAt, updatedAt, creator);
    }
}
