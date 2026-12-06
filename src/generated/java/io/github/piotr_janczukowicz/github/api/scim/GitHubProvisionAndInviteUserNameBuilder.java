package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProvisionAndInviteUserNameBuilder {

    private String givenName;
    private String familyName;
    private String formatted;

    private GitHubProvisionAndInviteUserNameBuilder() {}

    public static GitHubProvisionAndInviteUserNameBuilder builder() {
        return new GitHubProvisionAndInviteUserNameBuilder();
    }

    public static GitHubProvisionAndInviteUserNameBuilder builder(final GitHubProvisionAndInviteUserName from) {
        return new GitHubProvisionAndInviteUserNameBuilder()
                .givenName(from.givenName())
                .familyName(from.familyName())
                .formatted(from.formatted());
    }

    public GitHubProvisionAndInviteUserNameBuilder givenName(final String givenName) {
        this.givenName = givenName;
        return this;
    }

    public GitHubProvisionAndInviteUserNameBuilder familyName(final String familyName) {
        this.familyName = familyName;
        return this;
    }

    public GitHubProvisionAndInviteUserNameBuilder formatted(final String formatted) {
        this.formatted = formatted;
        return this;
    }

    public GitHubProvisionAndInviteUserName build() {
        return new GitHubProvisionAndInviteUserName(givenName, familyName, formatted);
    }
}
