package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubScimUserNameBuilder {

    private String givenName;
    private String familyName;
    private String formatted;

    private GitHubScimUserNameBuilder() {}

    public static GitHubScimUserNameBuilder builder() {
        return new GitHubScimUserNameBuilder();
    }

    public static GitHubScimUserNameBuilder builder(final GitHubScimUserName from) {
        return new GitHubScimUserNameBuilder()
                .givenName(from.givenName())
                .familyName(from.familyName())
                .formatted(from.formatted());
    }

    public GitHubScimUserNameBuilder givenName(final String givenName) {
        this.givenName = givenName;
        return this;
    }

    public GitHubScimUserNameBuilder familyName(final String familyName) {
        this.familyName = familyName;
        return this;
    }

    public GitHubScimUserNameBuilder formatted(final String formatted) {
        this.formatted = formatted;
        return this;
    }

    public GitHubScimUserName build() {
        return new GitHubScimUserName(givenName, familyName, formatted);
    }
}
