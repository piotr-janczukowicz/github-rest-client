package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageReplicationStatusBuilder {

    private GitHubManageReplicationStatusIndicator status;
    private List<GitHubManageReplicationStatusNode> nodes;

    private GitHubManageReplicationStatusBuilder() {}

    public static GitHubManageReplicationStatusBuilder builder() {
        return new GitHubManageReplicationStatusBuilder();
    }

    public static GitHubManageReplicationStatusBuilder builder(final GitHubManageReplicationStatus from) {
        return new GitHubManageReplicationStatusBuilder()
                .status(from.status())
                .nodes(from.nodes());
    }

    public GitHubManageReplicationStatusBuilder status(final GitHubManageReplicationStatusIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageReplicationStatusBuilder nodes(final List<GitHubManageReplicationStatusNode> nodes) {
        this.nodes = nodes;
        return this;
    }

    public GitHubManageReplicationStatus build() {
        return new GitHubManageReplicationStatus(status, nodes);
    }
}
