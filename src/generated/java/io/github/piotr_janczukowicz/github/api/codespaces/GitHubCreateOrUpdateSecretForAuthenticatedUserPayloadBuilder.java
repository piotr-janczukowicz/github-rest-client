package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder {

    private String encryptedValue;
    private String keyId;
    private List<String> selectedRepositoryIds;

    private GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder() {}

    public static GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder builder() {
        return new GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder();
    }

    public static GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder builder(final GitHubCreateOrUpdateSecretForAuthenticatedUserPayload from) {
        return new GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder()
                .encryptedValue(from.encryptedValue())
                .keyId(from.keyId())
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder encryptedValue(final String encryptedValue) {
        this.encryptedValue = encryptedValue;
        return this;
    }

    public GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder selectedRepositoryIds(final List<String> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubCreateOrUpdateSecretForAuthenticatedUserPayload build() {
        return new GitHubCreateOrUpdateSecretForAuthenticatedUserPayload(encryptedValue, keyId, selectedRepositoryIds);
    }
}
