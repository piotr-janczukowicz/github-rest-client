package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPublicKeyFullBuilder {

    private long id;
    private String key;
    private Long userId;
    private Long repositoryId;
    private String url;
    private String title;
    private boolean readOnly;
    private boolean verified;
    private Instant createdAt;
    private String addedBy;
    private Instant lastUsed;
    private Boolean enabled;

    private GitHubPublicKeyFullBuilder() {}

    public static GitHubPublicKeyFullBuilder builder() {
        return new GitHubPublicKeyFullBuilder();
    }

    public static GitHubPublicKeyFullBuilder builder(final GitHubPublicKeyFull from) {
        return new GitHubPublicKeyFullBuilder()
                .id(from.id())
                .key(from.key())
                .userId(from.userId())
                .repositoryId(from.repositoryId())
                .url(from.url())
                .title(from.title())
                .readOnly(from.readOnly())
                .verified(from.verified())
                .createdAt(from.createdAt())
                .addedBy(from.addedBy())
                .lastUsed(from.lastUsed())
                .enabled(from.enabled());
    }

    public GitHubPublicKeyFullBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPublicKeyFullBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubPublicKeyFullBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitHubPublicKeyFullBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubPublicKeyFullBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPublicKeyFullBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubPublicKeyFullBuilder readOnly(final boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    public GitHubPublicKeyFullBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubPublicKeyFullBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPublicKeyFullBuilder addedBy(final String addedBy) {
        this.addedBy = addedBy;
        return this;
    }

    public GitHubPublicKeyFullBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public GitHubPublicKeyFullBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubPublicKeyFull build() {
        return new GitHubPublicKeyFull(id, key, userId, repositoryId, url, title, readOnly, verified, createdAt, addedBy, lastUsed, enabled);
    }
}
