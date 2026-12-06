package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubIssueSearchResultItemLabelBuilder {

    private Long id;
    private String nodeId;
    private String url;
    private String name;
    private String color;
    private Boolean isDefault;
    private String description;
    private Instant archivedAt;
    private GitHubSimpleUser archivedBy;

    private GitHubIssueSearchResultItemLabelBuilder() {}

    public static GitHubIssueSearchResultItemLabelBuilder builder() {
        return new GitHubIssueSearchResultItemLabelBuilder();
    }

    public static GitHubIssueSearchResultItemLabelBuilder builder(final GitHubIssueSearchResultItemLabel from) {
        return new GitHubIssueSearchResultItemLabelBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .name(from.name())
                .color(from.color())
                .isDefault(from.isDefault())
                .description(from.description())
                .archivedAt(from.archivedAt())
                .archivedBy(from.archivedBy());
    }

    public GitHubIssueSearchResultItemLabelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueSearchResultItemLabelBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueSearchResultItemLabelBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueSearchResultItemLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueSearchResultItemLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubIssueSearchResultItemLabelBuilder isDefault(final Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubIssueSearchResultItemLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubIssueSearchResultItemLabelBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubIssueSearchResultItemLabelBuilder archivedBy(final GitHubSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubIssueSearchResultItemLabel build() {
        return new GitHubIssueSearchResultItemLabel(id, nodeId, url, name, color, isDefault, description, archivedAt, archivedBy);
    }
}
