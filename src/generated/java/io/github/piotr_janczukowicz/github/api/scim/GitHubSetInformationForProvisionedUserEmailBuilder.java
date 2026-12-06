package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetInformationForProvisionedUserEmailBuilder {

    private String type;
    private String value;
    private Boolean primary;

    private GitHubSetInformationForProvisionedUserEmailBuilder() {}

    public static GitHubSetInformationForProvisionedUserEmailBuilder builder() {
        return new GitHubSetInformationForProvisionedUserEmailBuilder();
    }

    public static GitHubSetInformationForProvisionedUserEmailBuilder builder(final GitHubSetInformationForProvisionedUserEmail from) {
        return new GitHubSetInformationForProvisionedUserEmailBuilder()
                .type(from.type())
                .value(from.value())
                .primary(from.primary());
    }

    public GitHubSetInformationForProvisionedUserEmailBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubSetInformationForProvisionedUserEmailBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubSetInformationForProvisionedUserEmailBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubSetInformationForProvisionedUserEmail build() {
        return new GitHubSetInformationForProvisionedUserEmail(type, value, primary);
    }
}
