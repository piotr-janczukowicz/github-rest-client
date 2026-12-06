package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubScimUserRoleBuilder {

    private String value;
    private Boolean primary;
    private String type;
    private String display;

    private GitHubScimUserRoleBuilder() {}

    public static GitHubScimUserRoleBuilder builder() {
        return new GitHubScimUserRoleBuilder();
    }

    public static GitHubScimUserRoleBuilder builder(final GitHubScimUserRole from) {
        return new GitHubScimUserRoleBuilder()
                .value(from.value())
                .primary(from.primary())
                .type(from.type())
                .display(from.display());
    }

    public GitHubScimUserRoleBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubScimUserRoleBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubScimUserRoleBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubScimUserRoleBuilder display(final String display) {
        this.display = display;
        return this;
    }

    public GitHubScimUserRole build() {
        return new GitHubScimUserRole(value, primary, type, display);
    }
}
