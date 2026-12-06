package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProvisionAndInviteUserEmailBuilder {

    private String value;
    private Boolean primary;
    private String type;

    private GitHubProvisionAndInviteUserEmailBuilder() {}

    public static GitHubProvisionAndInviteUserEmailBuilder builder() {
        return new GitHubProvisionAndInviteUserEmailBuilder();
    }

    public static GitHubProvisionAndInviteUserEmailBuilder builder(final GitHubProvisionAndInviteUserEmail from) {
        return new GitHubProvisionAndInviteUserEmailBuilder()
                .value(from.value())
                .primary(from.primary())
                .type(from.type());
    }

    public GitHubProvisionAndInviteUserEmailBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubProvisionAndInviteUserEmailBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubProvisionAndInviteUserEmailBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubProvisionAndInviteUserEmail build() {
        return new GitHubProvisionAndInviteUserEmail(value, primary, type);
    }
}
