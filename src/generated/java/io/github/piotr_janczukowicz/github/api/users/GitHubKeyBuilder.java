package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubKeyBuilder {

    private String key;
    private long id;
    private String url;
    private String title;
    private Instant createdAt;
    private boolean verified;
    private boolean readOnly;
    private Instant lastUsed;

    private GitHubKeyBuilder() {}

    public static GitHubKeyBuilder builder() {
        return new GitHubKeyBuilder();
    }

    public static GitHubKeyBuilder builder(final GitHubKey from) {
        return new GitHubKeyBuilder()
                .key(from.key())
                .id(from.id())
                .url(from.url())
                .title(from.title())
                .createdAt(from.createdAt())
                .verified(from.verified())
                .readOnly(from.readOnly())
                .lastUsed(from.lastUsed());
    }

    public GitHubKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubKeyBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubKeyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubKeyBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubKeyBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubKeyBuilder readOnly(final boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    public GitHubKeyBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public GitHubKey build() {
        return new GitHubKey(key, id, url, title, createdAt, verified, readOnly, lastUsed);
    }
}
