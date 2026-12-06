package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteTokenPayloadBuilder {

    private String accessToken;

    private GitHubDeleteTokenPayloadBuilder() {}

    public static GitHubDeleteTokenPayloadBuilder builder() {
        return new GitHubDeleteTokenPayloadBuilder();
    }

    public static GitHubDeleteTokenPayloadBuilder builder(final GitHubDeleteTokenPayload from) {
        return new GitHubDeleteTokenPayloadBuilder()
                .accessToken(from.accessToken());
    }

    public GitHubDeleteTokenPayloadBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitHubDeleteTokenPayload build() {
        return new GitHubDeleteTokenPayload(accessToken);
    }
}
