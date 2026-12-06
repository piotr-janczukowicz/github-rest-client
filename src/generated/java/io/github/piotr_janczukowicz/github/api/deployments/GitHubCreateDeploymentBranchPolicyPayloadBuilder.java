package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateDeploymentBranchPolicyPayloadBuilder {

    private String name;
    private GitHubDeploymentBranchPolicyType type;

    private GitHubCreateDeploymentBranchPolicyPayloadBuilder() {}

    public static GitHubCreateDeploymentBranchPolicyPayloadBuilder builder() {
        return new GitHubCreateDeploymentBranchPolicyPayloadBuilder();
    }

    public static GitHubCreateDeploymentBranchPolicyPayloadBuilder builder(final GitHubCreateDeploymentBranchPolicyPayload from) {
        return new GitHubCreateDeploymentBranchPolicyPayloadBuilder()
                .name(from.name())
                .type(from.type());
    }

    public GitHubCreateDeploymentBranchPolicyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateDeploymentBranchPolicyPayloadBuilder type(final GitHubDeploymentBranchPolicyType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateDeploymentBranchPolicyPayload build() {
        return new GitHubCreateDeploymentBranchPolicyPayload(name, type);
    }
}
