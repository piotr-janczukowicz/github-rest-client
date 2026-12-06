package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubResetTokenPayloadBuilder {

    private String accessToken;

    private GitHubResetTokenPayloadBuilder() {}

    public static GitHubResetTokenPayloadBuilder builder() {
        return new GitHubResetTokenPayloadBuilder();
    }

    public static GitHubResetTokenPayloadBuilder builder(final GitHubResetTokenPayload from) {
        return new GitHubResetTokenPayloadBuilder()
                .accessToken(from.accessToken());
    }

    public GitHubResetTokenPayloadBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitHubResetTokenPayload build() {
        return new GitHubResetTokenPayload(accessToken);
    }
}
