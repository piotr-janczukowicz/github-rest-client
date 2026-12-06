package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserNameResponseBuilder {

    private String formatted;
    private String familyName;
    private String givenName;
    private String middleName;

    private GitHubUserNameResponseBuilder() {}

    public static GitHubUserNameResponseBuilder builder() {
        return new GitHubUserNameResponseBuilder();
    }

    public static GitHubUserNameResponseBuilder builder(final GitHubUserNameResponse from) {
        return new GitHubUserNameResponseBuilder()
                .formatted(from.formatted())
                .familyName(from.familyName())
                .givenName(from.givenName())
                .middleName(from.middleName());
    }

    public GitHubUserNameResponseBuilder formatted(final String formatted) {
        this.formatted = formatted;
        return this;
    }

    public GitHubUserNameResponseBuilder familyName(final String familyName) {
        this.familyName = familyName;
        return this;
    }

    public GitHubUserNameResponseBuilder givenName(final String givenName) {
        this.givenName = givenName;
        return this;
    }

    public GitHubUserNameResponseBuilder middleName(final String middleName) {
        this.middleName = middleName;
        return this;
    }

    public GitHubUserNameResponse build() {
        return new GitHubUserNameResponse(formatted, familyName, givenName, middleName);
    }
}
