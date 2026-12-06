package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubEnterpriseBuilder {

    private String description;
    private String htmlUrl;
    private String websiteUrl;
    private long id;
    private String nodeId;
    private String name;
    private String slug;
    private Instant createdAt;
    private Instant updatedAt;
    private String avatarUrl;

    private GitHubEnterpriseBuilder() {}

    public static GitHubEnterpriseBuilder builder() {
        return new GitHubEnterpriseBuilder();
    }

    public static GitHubEnterpriseBuilder builder(final GitHubEnterprise from) {
        return new GitHubEnterpriseBuilder()
                .description(from.description())
                .htmlUrl(from.htmlUrl())
                .websiteUrl(from.websiteUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .slug(from.slug())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .avatarUrl(from.avatarUrl());
    }

    public GitHubEnterpriseBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubEnterpriseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubEnterpriseBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitHubEnterpriseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubEnterpriseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubEnterpriseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnterpriseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubEnterpriseBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubEnterprise build() {
        return new GitHubEnterprise(description, htmlUrl, websiteUrl, id, nodeId, name, slug, createdAt, updatedAt, avatarUrl);
    }
}
