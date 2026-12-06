package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeAllCredentialAuthorizationsResponseBuilder {

    private String message;
    private String warning;

    private GitHubRevokeAllCredentialAuthorizationsResponseBuilder() {}

    public static GitHubRevokeAllCredentialAuthorizationsResponseBuilder builder() {
        return new GitHubRevokeAllCredentialAuthorizationsResponseBuilder();
    }

    public static GitHubRevokeAllCredentialAuthorizationsResponseBuilder builder(final GitHubRevokeAllCredentialAuthorizationsResponse from) {
        return new GitHubRevokeAllCredentialAuthorizationsResponseBuilder()
                .message(from.message())
                .warning(from.warning());
    }

    public GitHubRevokeAllCredentialAuthorizationsResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubRevokeAllCredentialAuthorizationsResponseBuilder warning(final String warning) {
        this.warning = warning;
        return this;
    }

    public GitHubRevokeAllCredentialAuthorizationsResponse build() {
        return new GitHubRevokeAllCredentialAuthorizationsResponse(message, warning);
    }
}
