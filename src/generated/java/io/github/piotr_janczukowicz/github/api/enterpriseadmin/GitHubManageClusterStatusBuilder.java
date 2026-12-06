package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageClusterStatusBuilder {

    private GitHubManageClusterStatusIndicator status;
    private List<GitHubManageClusterStatusNode> nodes;

    private GitHubManageClusterStatusBuilder() {}

    public static GitHubManageClusterStatusBuilder builder() {
        return new GitHubManageClusterStatusBuilder();
    }

    public static GitHubManageClusterStatusBuilder builder(final GitHubManageClusterStatus from) {
        return new GitHubManageClusterStatusBuilder()
                .status(from.status())
                .nodes(from.nodes());
    }

    public GitHubManageClusterStatusBuilder status(final GitHubManageClusterStatusIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageClusterStatusBuilder nodes(final List<GitHubManageClusterStatusNode> nodes) {
        this.nodes = nodes;
        return this;
    }

    public GitHubManageClusterStatus build() {
        return new GitHubManageClusterStatus(status, nodes);
    }
}
