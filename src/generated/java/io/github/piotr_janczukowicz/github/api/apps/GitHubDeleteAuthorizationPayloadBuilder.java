package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteAuthorizationPayloadBuilder {

    private String accessToken;

    private GitHubDeleteAuthorizationPayloadBuilder() {}

    public static GitHubDeleteAuthorizationPayloadBuilder builder() {
        return new GitHubDeleteAuthorizationPayloadBuilder();
    }

    public static GitHubDeleteAuthorizationPayloadBuilder builder(final GitHubDeleteAuthorizationPayload from) {
        return new GitHubDeleteAuthorizationPayloadBuilder()
                .accessToken(from.accessToken());
    }

    public GitHubDeleteAuthorizationPayloadBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitHubDeleteAuthorizationPayload build() {
        return new GitHubDeleteAuthorizationPayload(accessToken);
    }
}
