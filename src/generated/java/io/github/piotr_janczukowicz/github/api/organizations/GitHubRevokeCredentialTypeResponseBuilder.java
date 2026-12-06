package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeCredentialTypeResponseBuilder {

    private String message;
    private String warning;

    private GitHubRevokeCredentialTypeResponseBuilder() {}

    public static GitHubRevokeCredentialTypeResponseBuilder builder() {
        return new GitHubRevokeCredentialTypeResponseBuilder();
    }

    public static GitHubRevokeCredentialTypeResponseBuilder builder(final GitHubRevokeCredentialTypeResponse from) {
        return new GitHubRevokeCredentialTypeResponseBuilder()
                .message(from.message())
                .warning(from.warning());
    }

    public GitHubRevokeCredentialTypeResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubRevokeCredentialTypeResponseBuilder warning(final String warning) {
        this.warning = warning;
        return this;
    }

    public GitHubRevokeCredentialTypeResponse build() {
        return new GitHubRevokeCredentialTypeResponse(message, warning);
    }
}
