package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWorkflowBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String path;
    private GitHubWorkflowState state;
    private Instant createdAt;
    private Instant updatedAt;
    private String url;
    private String htmlUrl;
    private String badgeUrl;
    private Instant deletedAt;

    private GitHubWorkflowBuilder() {}

    public static GitHubWorkflowBuilder builder() {
        return new GitHubWorkflowBuilder();
    }

    public static GitHubWorkflowBuilder builder(final GitHubWorkflow from) {
        return new GitHubWorkflowBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .path(from.path())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .badgeUrl(from.badgeUrl())
                .deletedAt(from.deletedAt());
    }

    public GitHubWorkflowBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubWorkflowBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubWorkflowBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubWorkflowBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWorkflowBuilder state(final GitHubWorkflowState state) {
        this.state = state;
        return this;
    }

    public GitHubWorkflowBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubWorkflowBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubWorkflowBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWorkflowBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWorkflowBuilder badgeUrl(final String badgeUrl) {
        this.badgeUrl = badgeUrl;
        return this;
    }

    public GitHubWorkflowBuilder deletedAt(final Instant deletedAt) {
        this.deletedAt = deletedAt;
        return this;
    }

    public GitHubWorkflow build() {
        return new GitHubWorkflow(id, nodeId, name, path, state, createdAt, updatedAt, url, htmlUrl, badgeUrl, deletedAt);
    }
}
