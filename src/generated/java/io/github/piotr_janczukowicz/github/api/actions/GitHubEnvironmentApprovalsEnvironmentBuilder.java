package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubEnvironmentApprovalsEnvironmentBuilder {

    private Long id;
    private String nodeId;
    private String name;
    private String url;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubEnvironmentApprovalsEnvironmentBuilder() {}

    public static GitHubEnvironmentApprovalsEnvironmentBuilder builder() {
        return new GitHubEnvironmentApprovalsEnvironmentBuilder();
    }

    public static GitHubEnvironmentApprovalsEnvironmentBuilder builder(final GitHubEnvironmentApprovalsEnvironment from) {
        return new GitHubEnvironmentApprovalsEnvironmentBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubEnvironmentApprovalsEnvironmentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubEnvironmentApprovalsEnvironmentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubEnvironmentApprovalsEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnvironmentApprovalsEnvironmentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubEnvironmentApprovalsEnvironmentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubEnvironmentApprovalsEnvironmentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnvironmentApprovalsEnvironmentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubEnvironmentApprovalsEnvironment build() {
        return new GitHubEnvironmentApprovalsEnvironment(id, nodeId, name, url, htmlUrl, createdAt, updatedAt);
    }
}
