package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssueTypeBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String description;
    private GitHubIssueTypeColor color;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean isEnabled;

    private GitHubIssueTypeBuilder() {}

    public static GitHubIssueTypeBuilder builder() {
        return new GitHubIssueTypeBuilder();
    }

    public static GitHubIssueTypeBuilder builder(final GitHubIssueType from) {
        return new GitHubIssueTypeBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .isEnabled(from.isEnabled());
    }

    public GitHubIssueTypeBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueTypeBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueTypeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueTypeBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubIssueTypeBuilder color(final GitHubIssueTypeColor color) {
        this.color = color;
        return this;
    }

    public GitHubIssueTypeBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueTypeBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueTypeBuilder isEnabled(final Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    public GitHubIssueType build() {
        return new GitHubIssueType(id, nodeId, name, description, color, createdAt, updatedAt, isEnabled);
    }
}
