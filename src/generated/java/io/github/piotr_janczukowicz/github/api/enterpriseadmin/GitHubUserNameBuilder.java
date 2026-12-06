package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserNameBuilder {

    private String formatted;
    private String familyName;
    private String givenName;
    private String middleName;

    private GitHubUserNameBuilder() {}

    public static GitHubUserNameBuilder builder() {
        return new GitHubUserNameBuilder();
    }

    public static GitHubUserNameBuilder builder(final GitHubUserName from) {
        return new GitHubUserNameBuilder()
                .formatted(from.formatted())
                .familyName(from.familyName())
                .givenName(from.givenName())
                .middleName(from.middleName());
    }

    public GitHubUserNameBuilder formatted(final String formatted) {
        this.formatted = formatted;
        return this;
    }

    public GitHubUserNameBuilder familyName(final String familyName) {
        this.familyName = familyName;
        return this;
    }

    public GitHubUserNameBuilder givenName(final String givenName) {
        this.givenName = givenName;
        return this;
    }

    public GitHubUserNameBuilder middleName(final String middleName) {
        this.middleName = middleName;
        return this;
    }

    public GitHubUserName build() {
        return new GitHubUserName(formatted, familyName, givenName, middleName);
    }
}
