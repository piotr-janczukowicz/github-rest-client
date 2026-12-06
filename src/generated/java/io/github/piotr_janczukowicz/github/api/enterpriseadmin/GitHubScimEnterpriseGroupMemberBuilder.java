package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubScimEnterpriseGroupMemberBuilder {

    private String value;
    private String displayName;

    private GitHubScimEnterpriseGroupMemberBuilder() {}

    public static GitHubScimEnterpriseGroupMemberBuilder builder() {
        return new GitHubScimEnterpriseGroupMemberBuilder();
    }

    public static GitHubScimEnterpriseGroupMemberBuilder builder(final GitHubScimEnterpriseGroupMember from) {
        return new GitHubScimEnterpriseGroupMemberBuilder()
                .value(from.value())
                .displayName(from.displayName());
    }

    public GitHubScimEnterpriseGroupMemberBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubScimEnterpriseGroupMemberBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubScimEnterpriseGroupMember build() {
        return new GitHubScimEnterpriseGroupMember(value, displayName);
    }
}
