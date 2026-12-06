package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder {

    private String encryptedValue;
    private String keyId;

    private GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder() {}

    public static GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder builder() {
        return new GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder();
    }

    public static GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder builder(final GitHubCreateOrUpdateEnvironmentSecretPayload from) {
        return new GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder()
                .encryptedValue(from.encryptedValue())
                .keyId(from.keyId());
    }

    public GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder encryptedValue(final String encryptedValue) {
        this.encryptedValue = encryptedValue;
        return this;
    }

    public GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubCreateOrUpdateEnvironmentSecretPayload build() {
        return new GitHubCreateOrUpdateEnvironmentSecretPayload(encryptedValue, keyId);
    }
}
