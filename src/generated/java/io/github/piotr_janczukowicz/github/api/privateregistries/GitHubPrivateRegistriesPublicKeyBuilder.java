package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPrivateRegistriesPublicKeyBuilder {

    private String keyId;
    private String key;

    private GitHubPrivateRegistriesPublicKeyBuilder() {}

    public static GitHubPrivateRegistriesPublicKeyBuilder builder() {
        return new GitHubPrivateRegistriesPublicKeyBuilder();
    }

    public static GitHubPrivateRegistriesPublicKeyBuilder builder(final GitHubPrivateRegistriesPublicKey from) {
        return new GitHubPrivateRegistriesPublicKeyBuilder()
                .keyId(from.keyId())
                .key(from.key());
    }

    public GitHubPrivateRegistriesPublicKeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubPrivateRegistriesPublicKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubPrivateRegistriesPublicKey build() {
        return new GitHubPrivateRegistriesPublicKey(keyId, key);
    }
}
