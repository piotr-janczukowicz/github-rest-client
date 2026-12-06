package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageConfigNodesBuilder {

    private GitHubManageClusterTopology topology;
    private List<GitHubManageConfigNodesNode> nodes;

    private GitHubManageConfigNodesBuilder() {}

    public static GitHubManageConfigNodesBuilder builder() {
        return new GitHubManageConfigNodesBuilder();
    }

    public static GitHubManageConfigNodesBuilder builder(final GitHubManageConfigNodes from) {
        return new GitHubManageConfigNodesBuilder()
                .topology(from.topology())
                .nodes(from.nodes());
    }

    public GitHubManageConfigNodesBuilder topology(final GitHubManageClusterTopology topology) {
        this.topology = topology;
        return this;
    }

    public GitHubManageConfigNodesBuilder nodes(final List<GitHubManageConfigNodesNode> nodes) {
        this.nodes = nodes;
        return this;
    }

    public GitHubManageConfigNodes build() {
        return new GitHubManageConfigNodes(topology, nodes);
    }
}
