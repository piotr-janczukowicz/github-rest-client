package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubSshSigningKeyBuilder {

    private String key;
    private long id;
    private String title;
    private Instant createdAt;

    private GitHubSshSigningKeyBuilder() {}

    public static GitHubSshSigningKeyBuilder builder() {
        return new GitHubSshSigningKeyBuilder();
    }

    public static GitHubSshSigningKeyBuilder builder(final GitHubSshSigningKey from) {
        return new GitHubSshSigningKeyBuilder()
                .key(from.key())
                .id(from.id())
                .title(from.title())
                .createdAt(from.createdAt());
    }

    public GitHubSshSigningKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubSshSigningKeyBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubSshSigningKeyBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubSshSigningKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubSshSigningKey build() {
        return new GitHubSshSigningKey(key, id, title, createdAt);
    }
}
