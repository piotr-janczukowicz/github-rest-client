package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueLabelBuilder {

    private Long id;
    private String nodeId;
    private String url;
    private String name;
    private String description;
    private String color;
    private Boolean isDefault;
    private GitHubSimpleUser archivedBy;

    private GitHubIssueLabelBuilder() {}

    public static GitHubIssueLabelBuilder builder() {
        return new GitHubIssueLabelBuilder();
    }

    public static GitHubIssueLabelBuilder builder(final GitHubIssueLabel from) {
        return new GitHubIssueLabelBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .isDefault(from.isDefault())
                .archivedBy(from.archivedBy());
    }

    public GitHubIssueLabelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubIssueLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubIssueLabelBuilder isDefault(final Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubIssueLabelBuilder archivedBy(final GitHubSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubIssueLabel build() {
        return new GitHubIssueLabel(id, nodeId, url, name, description, color, isDefault, archivedBy);
    }
}
