package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateDeploymentBranchPolicyPayloadBuilder {

    private String name;

    private GitHubUpdateDeploymentBranchPolicyPayloadBuilder() {}

    public static GitHubUpdateDeploymentBranchPolicyPayloadBuilder builder() {
        return new GitHubUpdateDeploymentBranchPolicyPayloadBuilder();
    }

    public static GitHubUpdateDeploymentBranchPolicyPayloadBuilder builder(final GitHubUpdateDeploymentBranchPolicyPayload from) {
        return new GitHubUpdateDeploymentBranchPolicyPayloadBuilder()
                .name(from.name());
    }

    public GitHubUpdateDeploymentBranchPolicyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateDeploymentBranchPolicyPayload build() {
        return new GitHubUpdateDeploymentBranchPolicyPayload(name);
    }
}
