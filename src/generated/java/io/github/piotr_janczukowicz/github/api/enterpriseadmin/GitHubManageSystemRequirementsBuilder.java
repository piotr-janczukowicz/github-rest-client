package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageSystemRequirementsBuilder {

    private GitHubManageChecksResultIndicator status;
    private List<GitHubManageSystemRequirementsNode> nodes;

    private GitHubManageSystemRequirementsBuilder() {}

    public static GitHubManageSystemRequirementsBuilder builder() {
        return new GitHubManageSystemRequirementsBuilder();
    }

    public static GitHubManageSystemRequirementsBuilder builder(final GitHubManageSystemRequirements from) {
        return new GitHubManageSystemRequirementsBuilder()
                .status(from.status())
                .nodes(from.nodes());
    }

    public GitHubManageSystemRequirementsBuilder status(final GitHubManageChecksResultIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageSystemRequirementsBuilder nodes(final List<GitHubManageSystemRequirementsNode> nodes) {
        this.nodes = nodes;
        return this;
    }

    public GitHubManageSystemRequirements build() {
        return new GitHubManageSystemRequirements(status, nodes);
    }
}
