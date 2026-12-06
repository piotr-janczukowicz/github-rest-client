package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageSystemRequirementsNodeBuilder {

    private String hostname;
    private GitHubManageChecksResultIndicator status;
    private List<GitHubManageSystemRequirementsNodeRolesStatus> rolesStatus;

    private GitHubManageSystemRequirementsNodeBuilder() {}

    public static GitHubManageSystemRequirementsNodeBuilder builder() {
        return new GitHubManageSystemRequirementsNodeBuilder();
    }

    public static GitHubManageSystemRequirementsNodeBuilder builder(final GitHubManageSystemRequirementsNode from) {
        return new GitHubManageSystemRequirementsNodeBuilder()
                .hostname(from.hostname())
                .status(from.status())
                .rolesStatus(from.rolesStatus());
    }

    public GitHubManageSystemRequirementsNodeBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageSystemRequirementsNodeBuilder status(final GitHubManageChecksResultIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageSystemRequirementsNodeBuilder rolesStatus(final List<GitHubManageSystemRequirementsNodeRolesStatus> rolesStatus) {
        this.rolesStatus = rolesStatus;
        return this;
    }

    public GitHubManageSystemRequirementsNode build() {
        return new GitHubManageSystemRequirementsNode(hostname, status, rolesStatus);
    }
}
