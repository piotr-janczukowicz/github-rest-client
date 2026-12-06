package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckTokenPayloadBuilder {

    private String accessToken;

    private GitHubCheckTokenPayloadBuilder() {}

    public static GitHubCheckTokenPayloadBuilder builder() {
        return new GitHubCheckTokenPayloadBuilder();
    }

    public static GitHubCheckTokenPayloadBuilder builder(final GitHubCheckTokenPayload from) {
        return new GitHubCheckTokenPayloadBuilder()
                .accessToken(from.accessToken());
    }

    public GitHubCheckTokenPayloadBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitHubCheckTokenPayload build() {
        return new GitHubCheckTokenPayload(accessToken);
    }
}
