package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubTopicSearchResultItemBuilder {

    private String name;
    private String displayName;
    private String shortDescription;
    private String description;
    private String createdBy;
    private String released;
    private Instant createdAt;
    private Instant updatedAt;
    private boolean featured;
    private boolean curated;
    private double score;
    private Integer repositoryCount;
    private String logoUrl;
    private List<GitHubSearchTextMatchItem> textMatches;
    private List<GitHubTopicSearchResultItemRelatedTopic> related;
    private List<GitHubTopicSearchResultItemRelatedTopic> aliases;

    private GitHubTopicSearchResultItemBuilder() {}

    public static GitHubTopicSearchResultItemBuilder builder() {
        return new GitHubTopicSearchResultItemBuilder();
    }

    public static GitHubTopicSearchResultItemBuilder builder(final GitHubTopicSearchResultItem from) {
        return new GitHubTopicSearchResultItemBuilder()
                .name(from.name())
                .displayName(from.displayName())
                .shortDescription(from.shortDescription())
                .description(from.description())
                .createdBy(from.createdBy())
                .released(from.released())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .featured(from.featured())
                .curated(from.curated())
                .score(from.score())
                .repositoryCount(from.repositoryCount())
                .logoUrl(from.logoUrl())
                .textMatches(from.textMatches())
                .related(from.related())
                .aliases(from.aliases());
    }

    public GitHubTopicSearchResultItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder shortDescription(final String shortDescription) {
        this.shortDescription = shortDescription;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder createdBy(final String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder released(final String released) {
        this.released = released;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder featured(final boolean featured) {
        this.featured = featured;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder curated(final boolean curated) {
        this.curated = curated;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder score(final double score) {
        this.score = score;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder repositoryCount(final Integer repositoryCount) {
        this.repositoryCount = repositoryCount;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder logoUrl(final String logoUrl) {
        this.logoUrl = logoUrl;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder textMatches(final List<GitHubSearchTextMatchItem> textMatches) {
        this.textMatches = textMatches;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder related(final List<GitHubTopicSearchResultItemRelatedTopic> related) {
        this.related = related;
        return this;
    }

    public GitHubTopicSearchResultItemBuilder aliases(final List<GitHubTopicSearchResultItemRelatedTopic> aliases) {
        this.aliases = aliases;
        return this;
    }

    public GitHubTopicSearchResultItem build() {
        return new GitHubTopicSearchResultItem(name, displayName, shortDescription, description, createdBy, released, createdAt, updatedAt, featured, curated, score, repositoryCount, logoUrl, textMatches, related, aliases);
    }
}
