package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDeploymentBranchPoliciesPageBuilder {

    private int totalCount;
    private List<GitHubDeploymentBranchPolicy> branchPolicies;

    private GitHubDeploymentBranchPoliciesPageBuilder() {}

    public static GitHubDeploymentBranchPoliciesPageBuilder builder() {
        return new GitHubDeploymentBranchPoliciesPageBuilder();
    }

    public static GitHubDeploymentBranchPoliciesPageBuilder builder(final GitHubDeploymentBranchPoliciesPage from) {
        return new GitHubDeploymentBranchPoliciesPageBuilder()
                .totalCount(from.totalCount())
                .branchPolicies(from.branchPolicies());
    }

    public GitHubDeploymentBranchPoliciesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubDeploymentBranchPoliciesPageBuilder branchPolicies(final List<GitHubDeploymentBranchPolicy> branchPolicies) {
        this.branchPolicies = branchPolicies;
        return this;
    }

    public GitHubDeploymentBranchPoliciesPage build() {
        return new GitHubDeploymentBranchPoliciesPage(totalCount, branchPolicies);
    }
}
