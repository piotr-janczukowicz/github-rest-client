package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubAutolinkBuilder {

    private long id;
    private String keyPrefix;
    private String urlTemplate;
    private boolean isAlphanumeric;
    private Instant updatedAt;

    private GitHubAutolinkBuilder() {}

    public static GitHubAutolinkBuilder builder() {
        return new GitHubAutolinkBuilder();
    }

    public static GitHubAutolinkBuilder builder(final GitHubAutolink from) {
        return new GitHubAutolinkBuilder()
                .id(from.id())
                .keyPrefix(from.keyPrefix())
                .urlTemplate(from.urlTemplate())
                .isAlphanumeric(from.isAlphanumeric())
                .updatedAt(from.updatedAt());
    }

    public GitHubAutolinkBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubAutolinkBuilder keyPrefix(final String keyPrefix) {
        this.keyPrefix = keyPrefix;
        return this;
    }

    public GitHubAutolinkBuilder urlTemplate(final String urlTemplate) {
        this.urlTemplate = urlTemplate;
        return this;
    }

    public GitHubAutolinkBuilder isAlphanumeric(final boolean isAlphanumeric) {
        this.isAlphanumeric = isAlphanumeric;
        return this;
    }

    public GitHubAutolinkBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubAutolink build() {
        return new GitHubAutolink(id, keyPrefix, urlTemplate, isAlphanumeric, updatedAt);
    }
}
