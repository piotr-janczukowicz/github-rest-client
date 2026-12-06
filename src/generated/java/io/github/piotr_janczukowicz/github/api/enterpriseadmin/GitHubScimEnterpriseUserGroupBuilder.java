package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubScimEnterpriseUserGroupBuilder {

    private String value;
    private String ref;
    private String display;

    private GitHubScimEnterpriseUserGroupBuilder() {}

    public static GitHubScimEnterpriseUserGroupBuilder builder() {
        return new GitHubScimEnterpriseUserGroupBuilder();
    }

    public static GitHubScimEnterpriseUserGroupBuilder builder(final GitHubScimEnterpriseUserGroup from) {
        return new GitHubScimEnterpriseUserGroupBuilder()
                .value(from.value())
                .ref(from.ref())
                .display(from.display());
    }

    public GitHubScimEnterpriseUserGroupBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubScimEnterpriseUserGroupBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubScimEnterpriseUserGroupBuilder display(final String display) {
        this.display = display;
        return this;
    }

    public GitHubScimEnterpriseUserGroup build() {
        return new GitHubScimEnterpriseUserGroup(value, ref, display);
    }
}
