package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubScimUserGroupBuilder {

    private String value;
    private String display;

    private GitHubScimUserGroupBuilder() {}

    public static GitHubScimUserGroupBuilder builder() {
        return new GitHubScimUserGroupBuilder();
    }

    public static GitHubScimUserGroupBuilder builder(final GitHubScimUserGroup from) {
        return new GitHubScimUserGroupBuilder()
                .value(from.value())
                .display(from.display());
    }

    public GitHubScimUserGroupBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubScimUserGroupBuilder display(final String display) {
        this.display = display;
        return this;
    }

    public GitHubScimUserGroup build() {
        return new GitHubScimUserGroup(value, display);
    }
}
