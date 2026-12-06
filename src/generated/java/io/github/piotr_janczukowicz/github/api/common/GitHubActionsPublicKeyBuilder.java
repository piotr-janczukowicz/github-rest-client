package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubActionsPublicKeyBuilder {

    private String keyId;
    private String key;
    private Long id;
    private String url;
    private String title;
    private Instant createdAt;

    private GitHubActionsPublicKeyBuilder() {}

    public static GitHubActionsPublicKeyBuilder builder() {
        return new GitHubActionsPublicKeyBuilder();
    }

    public static GitHubActionsPublicKeyBuilder builder(final GitHubActionsPublicKey from) {
        return new GitHubActionsPublicKeyBuilder()
                .keyId(from.keyId())
                .key(from.key())
                .id(from.id())
                .url(from.url())
                .title(from.title())
                .createdAt(from.createdAt());
    }

    public GitHubActionsPublicKeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubActionsPublicKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubActionsPublicKeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubActionsPublicKeyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubActionsPublicKeyBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubActionsPublicKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubActionsPublicKey build() {
        return new GitHubActionsPublicKey(keyId, key, id, url, title, createdAt);
    }
}
