package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubDiscussionCategoryBuilder {

    private Instant createdAt;
    private String description;
    private String emoji;
    private long id;
    private boolean isAnswerable;
    private String name;
    private String nodeId;
    private long repositoryId;
    private String slug;
    private Instant updatedAt;

    private GitHubDiscussionCategoryBuilder() {}

    public static GitHubDiscussionCategoryBuilder builder() {
        return new GitHubDiscussionCategoryBuilder();
    }

    public static GitHubDiscussionCategoryBuilder builder(final GitHubDiscussionCategory from) {
        return new GitHubDiscussionCategoryBuilder()
                .createdAt(from.createdAt())
                .description(from.description())
                .emoji(from.emoji())
                .id(from.id())
                .isAnswerable(from.isAnswerable())
                .name(from.name())
                .nodeId(from.nodeId())
                .repositoryId(from.repositoryId())
                .slug(from.slug())
                .updatedAt(from.updatedAt());
    }

    public GitHubDiscussionCategoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDiscussionCategoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubDiscussionCategoryBuilder emoji(final String emoji) {
        this.emoji = emoji;
        return this;
    }

    public GitHubDiscussionCategoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubDiscussionCategoryBuilder isAnswerable(final boolean isAnswerable) {
        this.isAnswerable = isAnswerable;
        return this;
    }

    public GitHubDiscussionCategoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDiscussionCategoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubDiscussionCategoryBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubDiscussionCategoryBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubDiscussionCategoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDiscussionCategory build() {
        return new GitHubDiscussionCategory(createdAt, description, emoji, id, isAnswerable, name, nodeId, repositoryId, slug, updatedAt);
    }
}
