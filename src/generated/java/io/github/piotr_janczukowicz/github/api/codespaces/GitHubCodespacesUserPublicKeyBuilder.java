package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodespacesUserPublicKeyBuilder {

    private String keyId;
    private String key;

    private GitHubCodespacesUserPublicKeyBuilder() {}

    public static GitHubCodespacesUserPublicKeyBuilder builder() {
        return new GitHubCodespacesUserPublicKeyBuilder();
    }

    public static GitHubCodespacesUserPublicKeyBuilder builder(final GitHubCodespacesUserPublicKey from) {
        return new GitHubCodespacesUserPublicKeyBuilder()
                .keyId(from.keyId())
                .key(from.key());
    }

    public GitHubCodespacesUserPublicKeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubCodespacesUserPublicKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubCodespacesUserPublicKey build() {
        return new GitHubCodespacesUserPublicKey(keyId, key);
    }
}
