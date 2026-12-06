package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetInformationForProvisionedUserNameBuilder {

    private String givenName;
    private String familyName;
    private String formatted;

    private GitHubSetInformationForProvisionedUserNameBuilder() {}

    public static GitHubSetInformationForProvisionedUserNameBuilder builder() {
        return new GitHubSetInformationForProvisionedUserNameBuilder();
    }

    public static GitHubSetInformationForProvisionedUserNameBuilder builder(final GitHubSetInformationForProvisionedUserName from) {
        return new GitHubSetInformationForProvisionedUserNameBuilder()
                .givenName(from.givenName())
                .familyName(from.familyName())
                .formatted(from.formatted());
    }

    public GitHubSetInformationForProvisionedUserNameBuilder givenName(final String givenName) {
        this.givenName = givenName;
        return this;
    }

    public GitHubSetInformationForProvisionedUserNameBuilder familyName(final String familyName) {
        this.familyName = familyName;
        return this;
    }

    public GitHubSetInformationForProvisionedUserNameBuilder formatted(final String formatted) {
        this.formatted = formatted;
        return this;
    }

    public GitHubSetInformationForProvisionedUserName build() {
        return new GitHubSetInformationForProvisionedUserName(givenName, familyName, formatted);
    }
}
