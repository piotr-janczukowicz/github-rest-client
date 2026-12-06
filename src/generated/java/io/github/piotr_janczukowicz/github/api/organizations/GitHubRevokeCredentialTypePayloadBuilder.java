package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeCredentialTypePayloadBuilder {

    private GitHubRevokeCredentialType credentialType;

    private GitHubRevokeCredentialTypePayloadBuilder() {}

    public static GitHubRevokeCredentialTypePayloadBuilder builder() {
        return new GitHubRevokeCredentialTypePayloadBuilder();
    }

    public static GitHubRevokeCredentialTypePayloadBuilder builder(final GitHubRevokeCredentialTypePayload from) {
        return new GitHubRevokeCredentialTypePayloadBuilder()
                .credentialType(from.credentialType());
    }

    public GitHubRevokeCredentialTypePayloadBuilder credentialType(final GitHubRevokeCredentialType credentialType) {
        this.credentialType = credentialType;
        return this;
    }

    public GitHubRevokeCredentialTypePayload build() {
        return new GitHubRevokeCredentialTypePayload(credentialType);
    }
}
