package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubActionsCacheBuilder {

    private Long id;
    private String ref;
    private String key;
    private String version;
    private Instant lastAccessedAt;
    private Instant createdAt;
    private Long sizeInBytes;

    private GitHubActionsCacheBuilder() {}

    public static GitHubActionsCacheBuilder builder() {
        return new GitHubActionsCacheBuilder();
    }

    public static GitHubActionsCacheBuilder builder(final GitHubActionsCache from) {
        return new GitHubActionsCacheBuilder()
                .id(from.id())
                .ref(from.ref())
                .key(from.key())
                .version(from.version())
                .lastAccessedAt(from.lastAccessedAt())
                .createdAt(from.createdAt())
                .sizeInBytes(from.sizeInBytes());
    }

    public GitHubActionsCacheBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubActionsCacheBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubActionsCacheBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubActionsCacheBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubActionsCacheBuilder lastAccessedAt(final Instant lastAccessedAt) {
        this.lastAccessedAt = lastAccessedAt;
        return this;
    }

    public GitHubActionsCacheBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubActionsCacheBuilder sizeInBytes(final Long sizeInBytes) {
        this.sizeInBytes = sizeInBytes;
        return this;
    }

    public GitHubActionsCache build() {
        return new GitHubActionsCache(id, ref, key, version, lastAccessedAt, createdAt, sizeInBytes);
    }
}
