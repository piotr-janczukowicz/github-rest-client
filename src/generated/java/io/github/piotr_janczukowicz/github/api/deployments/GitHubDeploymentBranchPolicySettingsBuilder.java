package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeploymentBranchPolicySettingsBuilder {

    private boolean protectedBranches;
    private boolean customBranchPolicies;

    private GitHubDeploymentBranchPolicySettingsBuilder() {}

    public static GitHubDeploymentBranchPolicySettingsBuilder builder() {
        return new GitHubDeploymentBranchPolicySettingsBuilder();
    }

    public static GitHubDeploymentBranchPolicySettingsBuilder builder(final GitHubDeploymentBranchPolicySettings from) {
        return new GitHubDeploymentBranchPolicySettingsBuilder()
                .protectedBranches(from.protectedBranches())
                .customBranchPolicies(from.customBranchPolicies());
    }

    public GitHubDeploymentBranchPolicySettingsBuilder protectedBranches(final boolean protectedBranches) {
        this.protectedBranches = protectedBranches;
        return this;
    }

    public GitHubDeploymentBranchPolicySettingsBuilder customBranchPolicies(final boolean customBranchPolicies) {
        this.customBranchPolicies = customBranchPolicies;
        return this;
    }

    public GitHubDeploymentBranchPolicySettings build() {
        return new GitHubDeploymentBranchPolicySettings(protectedBranches, customBranchPolicies);
    }
}
