package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeCredentialAuthorizationsForUserResponseBuilder {

    private String message;
    private String warning;

    private GitHubRevokeCredentialAuthorizationsForUserResponseBuilder() {}

    public static GitHubRevokeCredentialAuthorizationsForUserResponseBuilder builder() {
        return new GitHubRevokeCredentialAuthorizationsForUserResponseBuilder();
    }

    public static GitHubRevokeCredentialAuthorizationsForUserResponseBuilder builder(final GitHubRevokeCredentialAuthorizationsForUserResponse from) {
        return new GitHubRevokeCredentialAuthorizationsForUserResponseBuilder()
                .message(from.message())
                .warning(from.warning());
    }

    public GitHubRevokeCredentialAuthorizationsForUserResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubRevokeCredentialAuthorizationsForUserResponseBuilder warning(final String warning) {
        this.warning = warning;
        return this;
    }

    public GitHubRevokeCredentialAuthorizationsForUserResponse build() {
        return new GitHubRevokeCredentialAuthorizationsForUserResponse(message, warning);
    }
}
