package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder {

    private String message;

    private GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder() {}

    public static GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder builder() {
        return new GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder();
    }

    public static GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder builder(final GitHubRevokeDelegatedCredentialAuthorizationsResponse from) {
        return new GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder()
                .message(from.message());
    }

    public GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubRevokeDelegatedCredentialAuthorizationsResponse build() {
        return new GitHubRevokeDelegatedCredentialAuthorizationsResponse(message);
    }
}
