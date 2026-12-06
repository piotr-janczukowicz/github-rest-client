package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateUsernameForUserPayloadBuilder {

    private String login;

    private GitHubUpdateUsernameForUserPayloadBuilder() {}

    public static GitHubUpdateUsernameForUserPayloadBuilder builder() {
        return new GitHubUpdateUsernameForUserPayloadBuilder();
    }

    public static GitHubUpdateUsernameForUserPayloadBuilder builder(final GitHubUpdateUsernameForUserPayload from) {
        return new GitHubUpdateUsernameForUserPayloadBuilder()
                .login(from.login());
    }

    public GitHubUpdateUsernameForUserPayloadBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubUpdateUsernameForUserPayload build() {
        return new GitHubUpdateUsernameForUserPayload(login);
    }
}
