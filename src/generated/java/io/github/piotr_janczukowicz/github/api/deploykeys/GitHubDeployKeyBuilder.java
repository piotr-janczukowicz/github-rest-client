package io.github.piotr_janczukowicz.github.api.deploykeys;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubDeployKeyBuilder {

    private long id;
    private String key;
    private String url;
    private String title;
    private boolean verified;
    private Instant createdAt;
    private boolean readOnly;
    private String addedBy;
    private Instant lastUsed;
    private Boolean enabled;

    private GitHubDeployKeyBuilder() {}

    public static GitHubDeployKeyBuilder builder() {
        return new GitHubDeployKeyBuilder();
    }

    public static GitHubDeployKeyBuilder builder(final GitHubDeployKey from) {
        return new GitHubDeployKeyBuilder()
                .id(from.id())
                .key(from.key())
                .url(from.url())
                .title(from.title())
                .verified(from.verified())
                .createdAt(from.createdAt())
                .readOnly(from.readOnly())
                .addedBy(from.addedBy())
                .lastUsed(from.lastUsed())
                .enabled(from.enabled());
    }

    public GitHubDeployKeyBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubDeployKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubDeployKeyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDeployKeyBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubDeployKeyBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubDeployKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDeployKeyBuilder readOnly(final boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    public GitHubDeployKeyBuilder addedBy(final String addedBy) {
        this.addedBy = addedBy;
        return this;
    }

    public GitHubDeployKeyBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public GitHubDeployKeyBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubDeployKey build() {
        return new GitHubDeployKey(id, key, url, title, verified, createdAt, readOnly, addedBy, lastUsed, enabled);
    }
}
