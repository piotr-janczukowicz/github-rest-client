package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubSimpleCommitStatusBuilder {

    private String description;
    private long id;
    private String nodeId;
    private GitHubCommitStatusState state;
    private String context;
    private String targetUrl;
    private Boolean required;
    private String avatarUrl;
    private String url;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubSimpleCommitStatusBuilder() {}

    public static GitHubSimpleCommitStatusBuilder builder() {
        return new GitHubSimpleCommitStatusBuilder();
    }

    public static GitHubSimpleCommitStatusBuilder builder(final GitHubSimpleCommitStatus from) {
        return new GitHubSimpleCommitStatusBuilder()
                .description(from.description())
                .id(from.id())
                .nodeId(from.nodeId())
                .state(from.state())
                .context(from.context())
                .targetUrl(from.targetUrl())
                .required(from.required())
                .avatarUrl(from.avatarUrl())
                .url(from.url())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubSimpleCommitStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder state(final GitHubCommitStatusState state) {
        this.state = state;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubSimpleCommitStatusBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubSimpleCommitStatus build() {
        return new GitHubSimpleCommitStatus(description, id, nodeId, state, context, targetUrl, required, avatarUrl, url, createdAt, updatedAt);
    }
}
