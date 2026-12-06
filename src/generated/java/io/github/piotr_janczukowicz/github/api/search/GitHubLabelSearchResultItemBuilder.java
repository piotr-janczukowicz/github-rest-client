package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubLabelSearchResultItemBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String name;
    private String color;
    private boolean isDefault;
    private String description;
    private Instant archivedAt;
    private GitHubSimpleUser archivedBy;
    private double score;
    private List<GitHubSearchTextMatchItem> textMatches;

    private GitHubLabelSearchResultItemBuilder() {}

    public static GitHubLabelSearchResultItemBuilder builder() {
        return new GitHubLabelSearchResultItemBuilder();
    }

    public static GitHubLabelSearchResultItemBuilder builder(final GitHubLabelSearchResultItem from) {
        return new GitHubLabelSearchResultItemBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .name(from.name())
                .color(from.color())
                .isDefault(from.isDefault())
                .description(from.description())
                .archivedAt(from.archivedAt())
                .archivedBy(from.archivedBy())
                .score(from.score())
                .textMatches(from.textMatches());
    }

    public GitHubLabelSearchResultItemBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder archivedAt(final Instant archivedAt) {
        this.archivedAt = archivedAt;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder archivedBy(final GitHubSimpleUser archivedBy) {
        this.archivedBy = archivedBy;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder score(final double score) {
        this.score = score;
        return this;
    }

    public GitHubLabelSearchResultItemBuilder textMatches(final List<GitHubSearchTextMatchItem> textMatches) {
        this.textMatches = textMatches;
        return this;
    }

    public GitHubLabelSearchResultItem build() {
        return new GitHubLabelSearchResultItem(id, nodeId, url, name, color, isDefault, description, archivedAt, archivedBy, score, textMatches);
    }
}
