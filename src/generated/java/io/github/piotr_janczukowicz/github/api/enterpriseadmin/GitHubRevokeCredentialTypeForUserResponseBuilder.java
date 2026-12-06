package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeCredentialTypeForUserResponseBuilder {

    private String message;
    private String warning;

    private GitHubRevokeCredentialTypeForUserResponseBuilder() {}

    public static GitHubRevokeCredentialTypeForUserResponseBuilder builder() {
        return new GitHubRevokeCredentialTypeForUserResponseBuilder();
    }

    public static GitHubRevokeCredentialTypeForUserResponseBuilder builder(final GitHubRevokeCredentialTypeForUserResponse from) {
        return new GitHubRevokeCredentialTypeForUserResponseBuilder()
                .message(from.message())
                .warning(from.warning());
    }

    public GitHubRevokeCredentialTypeForUserResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubRevokeCredentialTypeForUserResponseBuilder warning(final String warning) {
        this.warning = warning;
        return this;
    }

    public GitHubRevokeCredentialTypeForUserResponse build() {
        return new GitHubRevokeCredentialTypeForUserResponse(message, warning);
    }
}
