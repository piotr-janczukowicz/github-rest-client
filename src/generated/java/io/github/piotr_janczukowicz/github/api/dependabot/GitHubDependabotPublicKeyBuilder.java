package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotPublicKeyBuilder {

    private String keyId;
    private String key;

    private GitHubDependabotPublicKeyBuilder() {}

    public static GitHubDependabotPublicKeyBuilder builder() {
        return new GitHubDependabotPublicKeyBuilder();
    }

    public static GitHubDependabotPublicKeyBuilder builder(final GitHubDependabotPublicKey from) {
        return new GitHubDependabotPublicKeyBuilder()
                .keyId(from.keyId())
                .key(from.key());
    }

    public GitHubDependabotPublicKeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubDependabotPublicKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubDependabotPublicKey build() {
        return new GitHubDependabotPublicKey(keyId, key);
    }
}
