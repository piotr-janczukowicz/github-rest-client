package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeAllCredentialAuthorizationsPayloadBuilder {

    private Boolean revokeCredentials;

    private GitHubRevokeAllCredentialAuthorizationsPayloadBuilder() {}

    public static GitHubRevokeAllCredentialAuthorizationsPayloadBuilder builder() {
        return new GitHubRevokeAllCredentialAuthorizationsPayloadBuilder();
    }

    public static GitHubRevokeAllCredentialAuthorizationsPayloadBuilder builder(final GitHubRevokeAllCredentialAuthorizationsPayload from) {
        return new GitHubRevokeAllCredentialAuthorizationsPayloadBuilder()
                .revokeCredentials(from.revokeCredentials());
    }

    public GitHubRevokeAllCredentialAuthorizationsPayloadBuilder revokeCredentials(final Boolean revokeCredentials) {
        this.revokeCredentials = revokeCredentials;
        return this;
    }

    public GitHubRevokeAllCredentialAuthorizationsPayload build() {
        return new GitHubRevokeAllCredentialAuthorizationsPayload(revokeCredentials);
    }
}
