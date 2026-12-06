package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubIntegrationBuilder {

    private long id;
    private String slug;
    private String nodeId;
    private String clientId;
    private GitHubIntegrationOwner owner;
    private String name;
    private String description;
    private String externalUrl;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubIntegrationPermissions permissions;
    private List<String> events;
    private Integer installationsCount;

    private GitHubIntegrationBuilder() {}

    public static GitHubIntegrationBuilder builder() {
        return new GitHubIntegrationBuilder();
    }

    public static GitHubIntegrationBuilder builder(final GitHubIntegration from) {
        return new GitHubIntegrationBuilder()
                .id(from.id())
                .slug(from.slug())
                .nodeId(from.nodeId())
                .clientId(from.clientId())
                .owner(from.owner())
                .name(from.name())
                .description(from.description())
                .externalUrl(from.externalUrl())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .permissions(from.permissions())
                .events(from.events())
                .installationsCount(from.installationsCount());
    }

    public GitHubIntegrationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIntegrationBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubIntegrationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIntegrationBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubIntegrationBuilder owner(final GitHubIntegrationOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubIntegrationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIntegrationBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubIntegrationBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubIntegrationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubIntegrationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIntegrationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIntegrationBuilder permissions(final GitHubIntegrationPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubIntegrationBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubIntegrationBuilder installationsCount(final Integer installationsCount) {
        this.installationsCount = installationsCount;
        return this;
    }

    public GitHubIntegration build() {
        return new GitHubIntegration(id, slug, nodeId, clientId, owner, name, description, externalUrl, htmlUrl, createdAt, updatedAt, permissions, events, installationsCount);
    }
}
