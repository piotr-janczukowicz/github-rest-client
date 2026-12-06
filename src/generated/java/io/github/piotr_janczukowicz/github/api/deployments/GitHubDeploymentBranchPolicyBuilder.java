package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeploymentBranchPolicyBuilder {

    private Long id;
    private String nodeId;
    private String name;
    private GitHubDeploymentBranchPolicyType type;

    private GitHubDeploymentBranchPolicyBuilder() {}

    public static GitHubDeploymentBranchPolicyBuilder builder() {
        return new GitHubDeploymentBranchPolicyBuilder();
    }

    public static GitHubDeploymentBranchPolicyBuilder builder(final GitHubDeploymentBranchPolicy from) {
        return new GitHubDeploymentBranchPolicyBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .type(from.type());
    }

    public GitHubDeploymentBranchPolicyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubDeploymentBranchPolicyBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubDeploymentBranchPolicyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDeploymentBranchPolicyBuilder type(final GitHubDeploymentBranchPolicyType type) {
        this.type = type;
        return this;
    }

    public GitHubDeploymentBranchPolicy build() {
        return new GitHubDeploymentBranchPolicy(id, nodeId, name, type);
    }
}
