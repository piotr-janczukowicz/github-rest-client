package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder {

    private Boolean revokeCredentials;

    private GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder() {}

    public static GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder builder() {
        return new GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder();
    }

    public static GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder builder(final GitHubRevokeCredentialAuthorizationsForUserPayload from) {
        return new GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder()
                .revokeCredentials(from.revokeCredentials());
    }

    public GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder revokeCredentials(final Boolean revokeCredentials) {
        this.revokeCredentials = revokeCredentials;
        return this;
    }

    public GitHubRevokeCredentialAuthorizationsForUserPayload build() {
        return new GitHubRevokeCredentialAuthorizationsForUserPayload(revokeCredentials);
    }
}
