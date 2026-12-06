package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubProjectItemBuilder {

    private long id;
    private String nodeId;
    private String projectUrl;
    private GitHubProjectItemContentType contentType;
    private Map<String, Object> content;
    private GitHubSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant archivedAt;
    private String itemUrl;
    private List<Map<String, Object>> fields;

    private GitHubProjectItemBuilder() {}

    public static GitHubProjectItemBuilder builder() {
        return new GitHubProjectItemBuilder();
    }

    public static GitHubProjectItemBuilder builder(final GitHubProjectItem from) {
        return new GitHubProjectItemBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .projectUrl(from.projectUrl())
                .contentType(from.contentType())
                .content(from.content())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .archivedAt(from.archivedAt())
                .itemUrl(from.itemUrl())
                .fields(from.fields());
    }

    public GitHubProjectItemBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubProjectItemBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubProjectItemBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubProjectItemBuilder contentType(final GitHubProjectItemContentType contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubProjectItemBuilder content(final Map<String, Object> content) {
        this.content = content;
        return this;
    }

    public GitHubProjectItemBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubProjectItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubProjectItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubProjectItemBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubProjectItemBuilder itemUrl(final String itemUrl) {
        this.itemUrl = itemUrl;
        return this;
    }

    public GitHubProjectItemBuilder fields(final List<Map<String, Object>> fields) {
        this.fields = fields;
        return this;
    }

    public GitHubProjectItem build() {
        return new GitHubProjectItem(id, nodeId, projectUrl, contentType, content, creator, createdAt, updatedAt, archivedAt, itemUrl, fields);
    }
}
