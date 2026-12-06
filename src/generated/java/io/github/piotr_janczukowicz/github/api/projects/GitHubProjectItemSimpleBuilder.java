package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubProjectItemContent;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubProjectItemSimpleBuilder {

    private long id;
    private String nodeId;
    private GitHubProjectItemContent content;
    private GitHubProjectItemContentType contentType;
    private GitHubSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant archivedAt;
    private String projectUrl;
    private String itemUrl;

    private GitHubProjectItemSimpleBuilder() {}

    public static GitHubProjectItemSimpleBuilder builder() {
        return new GitHubProjectItemSimpleBuilder();
    }

    public static GitHubProjectItemSimpleBuilder builder(final GitHubProjectItemSimple from) {
        return new GitHubProjectItemSimpleBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .content(from.content())
                .contentType(from.contentType())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .archivedAt(from.archivedAt())
                .projectUrl(from.projectUrl())
                .itemUrl(from.itemUrl());
    }

    public GitHubProjectItemSimpleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubProjectItemSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubProjectItemSimpleBuilder content(final GitHubProjectItemContent content) {
        this.content = content;
        return this;
    }

    public GitHubProjectItemSimpleBuilder contentType(final GitHubProjectItemContentType contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubProjectItemSimpleBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubProjectItemSimpleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubProjectItemSimpleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubProjectItemSimpleBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubProjectItemSimpleBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubProjectItemSimpleBuilder itemUrl(final String itemUrl) {
        this.itemUrl = itemUrl;
        return this;
    }

    public GitHubProjectItemSimple build() {
        return new GitHubProjectItemSimple(id, nodeId, content, contentType, creator, createdAt, updatedAt, archivedAt, projectUrl, itemUrl);
    }
}
