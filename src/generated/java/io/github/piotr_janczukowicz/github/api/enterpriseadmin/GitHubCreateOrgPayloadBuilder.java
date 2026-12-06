package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateOrgPayloadBuilder {

    private String login;
    private String admin;
    private String profileName;

    private GitHubCreateOrgPayloadBuilder() {}

    public static GitHubCreateOrgPayloadBuilder builder() {
        return new GitHubCreateOrgPayloadBuilder();
    }

    public static GitHubCreateOrgPayloadBuilder builder(final GitHubCreateOrgPayload from) {
        return new GitHubCreateOrgPayloadBuilder()
                .login(from.login())
                .admin(from.admin())
                .profileName(from.profileName());
    }

    public GitHubCreateOrgPayloadBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubCreateOrgPayloadBuilder admin(final String admin) {
        this.admin = admin;
        return this;
    }

    public GitHubCreateOrgPayloadBuilder profileName(final String profileName) {
        this.profileName = profileName;
        return this;
    }

    public GitHubCreateOrgPayload build() {
        return new GitHubCreateOrgPayload(login, admin, profileName);
    }
}
