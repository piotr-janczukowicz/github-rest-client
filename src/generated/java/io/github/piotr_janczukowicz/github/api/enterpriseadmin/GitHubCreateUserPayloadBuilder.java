package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateUserPayloadBuilder {

    private String login;
    private String email;
    private Boolean suspended;

    private GitHubCreateUserPayloadBuilder() {}

    public static GitHubCreateUserPayloadBuilder builder() {
        return new GitHubCreateUserPayloadBuilder();
    }

    public static GitHubCreateUserPayloadBuilder builder(final GitHubCreateUserPayload from) {
        return new GitHubCreateUserPayloadBuilder()
                .login(from.login())
                .email(from.email())
                .suspended(from.suspended());
    }

    public GitHubCreateUserPayloadBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubCreateUserPayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubCreateUserPayloadBuilder suspended(final Boolean suspended) {
        this.suspended = suspended;
        return this;
    }

    public GitHubCreateUserPayload build() {
        return new GitHubCreateUserPayload(login, email, suspended);
    }
}
