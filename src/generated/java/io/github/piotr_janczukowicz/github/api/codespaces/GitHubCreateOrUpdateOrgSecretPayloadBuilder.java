package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateOrgSecretPayloadBuilder {

    private String encryptedValue;
    private String keyId;
    private GitHubCodespacesSecretVisibility visibility;
    private List<Long> selectedRepositoryIds;

    private GitHubCreateOrUpdateOrgSecretPayloadBuilder() {}

    public static GitHubCreateOrUpdateOrgSecretPayloadBuilder builder() {
        return new GitHubCreateOrUpdateOrgSecretPayloadBuilder();
    }

    public static GitHubCreateOrUpdateOrgSecretPayloadBuilder builder(final GitHubCreateOrUpdateOrgSecretPayload from) {
        return new GitHubCreateOrUpdateOrgSecretPayloadBuilder()
                .encryptedValue(from.encryptedValue())
                .keyId(from.keyId())
                .visibility(from.visibility())
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubCreateOrUpdateOrgSecretPayloadBuilder encryptedValue(final String encryptedValue) {
        this.encryptedValue = encryptedValue;
        return this;
    }

    public GitHubCreateOrUpdateOrgSecretPayloadBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubCreateOrUpdateOrgSecretPayloadBuilder visibility(final GitHubCodespacesSecretVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateOrUpdateOrgSecretPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubCreateOrUpdateOrgSecretPayload build() {
        return new GitHubCreateOrUpdateOrgSecretPayload(encryptedValue, keyId, visibility, selectedRepositoryIds);
    }
}
