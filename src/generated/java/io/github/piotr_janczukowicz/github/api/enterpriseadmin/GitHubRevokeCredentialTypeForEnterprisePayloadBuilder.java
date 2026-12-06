package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeCredentialTypeForEnterprisePayloadBuilder {

    private GitHubRevokeCredentialTypeForEnterpriseCredentialType credentialType;
    private Boolean revokeCredentials;

    private GitHubRevokeCredentialTypeForEnterprisePayloadBuilder() {}

    public static GitHubRevokeCredentialTypeForEnterprisePayloadBuilder builder() {
        return new GitHubRevokeCredentialTypeForEnterprisePayloadBuilder();
    }

    public static GitHubRevokeCredentialTypeForEnterprisePayloadBuilder builder(final GitHubRevokeCredentialTypeForEnterprisePayload from) {
        return new GitHubRevokeCredentialTypeForEnterprisePayloadBuilder()
                .credentialType(from.credentialType())
                .revokeCredentials(from.revokeCredentials());
    }

    public GitHubRevokeCredentialTypeForEnterprisePayloadBuilder credentialType(final GitHubRevokeCredentialTypeForEnterpriseCredentialType credentialType) {
        this.credentialType = credentialType;
        return this;
    }

    public GitHubRevokeCredentialTypeForEnterprisePayloadBuilder revokeCredentials(final Boolean revokeCredentials) {
        this.revokeCredentials = revokeCredentials;
        return this;
    }

    public GitHubRevokeCredentialTypeForEnterprisePayload build() {
        return new GitHubRevokeCredentialTypeForEnterprisePayload(credentialType, revokeCredentials);
    }
}
