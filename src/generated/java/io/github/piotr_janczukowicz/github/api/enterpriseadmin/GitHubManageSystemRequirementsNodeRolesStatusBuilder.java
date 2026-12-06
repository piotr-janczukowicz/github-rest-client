package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSystemRequirementsNodeRolesStatusBuilder {

    private GitHubManageChecksResultIndicator status;
    private String role;

    private GitHubManageSystemRequirementsNodeRolesStatusBuilder() {}

    public static GitHubManageSystemRequirementsNodeRolesStatusBuilder builder() {
        return new GitHubManageSystemRequirementsNodeRolesStatusBuilder();
    }

    public static GitHubManageSystemRequirementsNodeRolesStatusBuilder builder(final GitHubManageSystemRequirementsNodeRolesStatus from) {
        return new GitHubManageSystemRequirementsNodeRolesStatusBuilder()
                .status(from.status())
                .role(from.role());
    }

    public GitHubManageSystemRequirementsNodeRolesStatusBuilder status(final GitHubManageChecksResultIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageSystemRequirementsNodeRolesStatusBuilder role(final String role) {
        this.role = role;
        return this;
    }

    public GitHubManageSystemRequirementsNodeRolesStatus build() {
        return new GitHubManageSystemRequirementsNodeRolesStatus(status, role);
    }
}
