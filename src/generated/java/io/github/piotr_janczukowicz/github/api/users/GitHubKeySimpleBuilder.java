package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubKeySimpleBuilder {

    private long id;
    private String key;
    private Instant createdAt;
    private Instant lastUsed;

    private GitHubKeySimpleBuilder() {}

    public static GitHubKeySimpleBuilder builder() {
        return new GitHubKeySimpleBuilder();
    }

    public static GitHubKeySimpleBuilder builder(final GitHubKeySimple from) {
        return new GitHubKeySimpleBuilder()
                .id(from.id())
                .key(from.key())
                .createdAt(from.createdAt())
                .lastUsed(from.lastUsed());
    }

    public GitHubKeySimpleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubKeySimpleBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubKeySimpleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubKeySimpleBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public GitHubKeySimple build() {
        return new GitHubKeySimple(id, key, createdAt, lastUsed);
    }
}
