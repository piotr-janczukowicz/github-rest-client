package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubPullRequestLabelItemBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String name;
    private String description;
    private String color;
    private boolean isDefault;
    private GitHubSimpleUser archivedBy;
    private Instant archivedAt;

    private GitHubPullRequestLabelItemBuilder() {}

    public static GitHubPullRequestLabelItemBuilder builder() {
        return new GitHubPullRequestLabelItemBuilder();
    }

    public static GitHubPullRequestLabelItemBuilder builder(final GitHubPullRequestLabelItem from) {
        return new GitHubPullRequestLabelItemBuilder()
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

    public GitHubPullRequestLabelItemBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestLabelItemBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestLabelItemBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestLabelItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPullRequestLabelItemBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubPullRequestLabelItemBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubPullRequestLabelItemBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubPullRequestLabelItemBuilder archivedBy(final GitHubSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubPullRequestLabelItemBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubPullRequestLabelItem build() {
        return new GitHubPullRequestLabelItem(id, nodeId, url, name, description, color, isDefault, archivedBy, archivedAt);
    }
}
