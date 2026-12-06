package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubLabelBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String name;
    private String description;
    private String color;
    private boolean isDefault;
    private Instant archivedAt;
    private GitHubSimpleUser archivedBy;

    private GitHubLabelBuilder() {}

    public static GitHubLabelBuilder builder() {
        return new GitHubLabelBuilder();
    }

    public static GitHubLabelBuilder builder(final GitHubLabel from) {
        return new GitHubLabelBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .isDefault(from.isDefault())
                .archivedAt(from.archivedAt())
                .archivedBy(from.archivedBy());
    }

    public GitHubLabelBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubLabelBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubLabelBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubLabelBuilder archivedBy(final GitHubSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubLabel build() {
        return new GitHubLabel(id, nodeId, url, name, description, color, isDefault, archivedAt, archivedBy);
    }
}
