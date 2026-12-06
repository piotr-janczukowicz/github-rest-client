package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserRoleBuilder {

    private String display;
    private String type;
    private GitHubUserRoleValue value;
    private Boolean primary;

    private GitHubUserRoleBuilder() {}

    public static GitHubUserRoleBuilder builder() {
        return new GitHubUserRoleBuilder();
    }

    public static GitHubUserRoleBuilder builder(final GitHubUserRole from) {
        return new GitHubUserRoleBuilder()
                .display(from.display())
                .type(from.type())
                .value(from.value())
                .primary(from.primary());
    }

    public GitHubUserRoleBuilder display(final String display) {
        this.display = display;
        return this;
    }

    public GitHubUserRoleBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubUserRoleBuilder value(final GitHubUserRoleValue value) {
        this.value = value;
        return this;
    }

    public GitHubUserRoleBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubUserRole build() {
        return new GitHubUserRole(display, type, value, primary);
    }
}
