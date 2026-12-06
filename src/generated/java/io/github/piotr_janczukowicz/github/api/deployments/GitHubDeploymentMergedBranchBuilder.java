package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeploymentMergedBranchBuilder {

    private String message;

    private GitHubDeploymentMergedBranchBuilder() {}

    public static GitHubDeploymentMergedBranchBuilder builder() {
        return new GitHubDeploymentMergedBranchBuilder();
    }

    public static GitHubDeploymentMergedBranchBuilder builder(final GitHubDeploymentMergedBranch from) {
        return new GitHubDeploymentMergedBranchBuilder()
                .message(from.message());
    }

    public GitHubDeploymentMergedBranchBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubDeploymentMergedBranch build() {
        return new GitHubDeploymentMergedBranch(message);
    }
}
