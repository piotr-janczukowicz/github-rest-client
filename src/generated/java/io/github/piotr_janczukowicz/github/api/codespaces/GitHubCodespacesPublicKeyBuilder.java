package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodespacesPublicKeyBuilder {

    private String keyId;
    private String key;
    private Long id;
    private String url;
    private String title;
    private Instant createdAt;

    private GitHubCodespacesPublicKeyBuilder() {}

    public static GitHubCodespacesPublicKeyBuilder builder() {
        return new GitHubCodespacesPublicKeyBuilder();
    }

    public static GitHubCodespacesPublicKeyBuilder builder(final GitHubCodespacesPublicKey from) {
        return new GitHubCodespacesPublicKeyBuilder()
                .keyId(from.keyId())
                .key(from.key())
                .id(from.id())
                .url(from.url())
                .title(from.title())
                .createdAt(from.createdAt());
    }

    public GitHubCodespacesPublicKeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubCodespacesPublicKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubCodespacesPublicKeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCodespacesPublicKeyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodespacesPublicKeyBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCodespacesPublicKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodespacesPublicKey build() {
        return new GitHubCodespacesPublicKey(keyId, key, id, url, title, createdAt);
    }
}
