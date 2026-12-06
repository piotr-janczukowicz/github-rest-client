package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateOrUpdateRepoSecretPayloadBuilder {

    private String encryptedValue;
    private String keyId;

    private GitHubCreateOrUpdateRepoSecretPayloadBuilder() {}

    public static GitHubCreateOrUpdateRepoSecretPayloadBuilder builder() {
        return new GitHubCreateOrUpdateRepoSecretPayloadBuilder();
    }

    public static GitHubCreateOrUpdateRepoSecretPayloadBuilder builder(final GitHubCreateOrUpdateRepoSecretPayload from) {
        return new GitHubCreateOrUpdateRepoSecretPayloadBuilder()
                .encryptedValue(from.encryptedValue())
                .keyId(from.keyId());
    }

    public GitHubCreateOrUpdateRepoSecretPayloadBuilder encryptedValue(final String encryptedValue) {
        this.encryptedValue = encryptedValue;
        return this;
    }

    public GitHubCreateOrUpdateRepoSecretPayloadBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubCreateOrUpdateRepoSecretPayload build() {
        return new GitHubCreateOrUpdateRepoSecretPayload(encryptedValue, keyId);
    }
}
