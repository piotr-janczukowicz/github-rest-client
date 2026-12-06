package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeCredentialTypeForUserPayloadBuilder {

    private GitHubRevokeCredentialTypeForUserCredentialType credentialType;

    private GitHubRevokeCredentialTypeForUserPayloadBuilder() {}

    public static GitHubRevokeCredentialTypeForUserPayloadBuilder builder() {
        return new GitHubRevokeCredentialTypeForUserPayloadBuilder();
    }

    public static GitHubRevokeCredentialTypeForUserPayloadBuilder builder(final GitHubRevokeCredentialTypeForUserPayload from) {
        return new GitHubRevokeCredentialTypeForUserPayloadBuilder()
                .credentialType(from.credentialType());
    }

    public GitHubRevokeCredentialTypeForUserPayloadBuilder credentialType(final GitHubRevokeCredentialTypeForUserCredentialType credentialType) {
        this.credentialType = credentialType;
        return this;
    }

    public GitHubRevokeCredentialTypeForUserPayload build() {
        return new GitHubRevokeCredentialTypeForUserPayload(credentialType);
    }
}
