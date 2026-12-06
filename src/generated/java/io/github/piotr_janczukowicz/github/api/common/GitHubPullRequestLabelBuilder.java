package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPullRequestLabelBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String name;
    private String description;
    private String color;
    private boolean isDefault;
    private GitHubSimpleUser archivedBy;
    private Instant archivedAt;

    private GitHubPullRequestLabelBuilder() {}

    public static GitHubPullRequestLabelBuilder builder() {
        return new GitHubPullRequestLabelBuilder();
    }

    public static GitHubPullRequestLabelBuilder builder(final GitHubPullRequestLabel from) {
        return new GitHubPullRequestLabelBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .isDefault(from.isDefault())
                .archivedBy(from.archivedBy())
                .archivedAt(from.archivedAt());
    }

    public GitHubPullRequestLabelBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPullRequestLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubPullRequestLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubPullRequestLabelBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubPullRequestLabelBuilder archivedBy(final GitHubSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubPullRequestLabelBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubPullRequestLabel build() {
        return new GitHubPullRequestLabel(id, nodeId, url, name, description, color, isDefault, archivedBy, archivedAt);
    }
}
