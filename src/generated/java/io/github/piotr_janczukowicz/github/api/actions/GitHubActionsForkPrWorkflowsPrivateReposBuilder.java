package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsForkPrWorkflowsPrivateReposBuilder {

    private boolean runWorkflowsFromForkPullRequests;
    private boolean sendWriteTokensToWorkflows;
    private boolean sendSecretsAndVariables;
    private boolean requireApprovalForForkPrWorkflows;

    private GitHubActionsForkPrWorkflowsPrivateReposBuilder() {}

    public static GitHubActionsForkPrWorkflowsPrivateReposBuilder builder() {
        return new GitHubActionsForkPrWorkflowsPrivateReposBuilder();
    }

    public static GitHubActionsForkPrWorkflowsPrivateReposBuilder builder(final GitHubActionsForkPrWorkflowsPrivateRepos from) {
        return new GitHubActionsForkPrWorkflowsPrivateReposBuilder()
                .runWorkflowsFromForkPullRequests(from.runWorkflowsFromForkPullRequests())
                .sendWriteTokensToWorkflows(from.sendWriteTokensToWorkflows())
                .sendSecretsAndVariables(from.sendSecretsAndVariables())
                .requireApprovalForForkPrWorkflows(from.requireApprovalForForkPrWorkflows());
    }

    public GitHubActionsForkPrWorkflowsPrivateReposBuilder runWorkflowsFromForkPullRequests(final boolean runWorkflowsFromForkPullRequests) {
        this.runWorkflowsFromForkPullRequests = runWorkflowsFromForkPullRequests;
        return this;
    }

    public GitHubActionsForkPrWorkflowsPrivateReposBuilder sendWriteTokensToWorkflows(final boolean sendWriteTokensToWorkflows) {
        this.sendWriteTokensToWorkflows = sendWriteTokensToWorkflows;
        return this;
    }

    public GitHubActionsForkPrWorkflowsPrivateReposBuilder sendSecretsAndVariables(final boolean sendSecretsAndVariables) {
        this.sendSecretsAndVariables = sendSecretsAndVariables;
        return this;
    }

    public GitHubActionsForkPrWorkflowsPrivateReposBuilder requireApprovalForForkPrWorkflows(final boolean requireApprovalForForkPrWorkflows) {
        this.requireApprovalForForkPrWorkflows = requireApprovalForForkPrWorkflows;
        return this;
    }

    public GitHubActionsForkPrWorkflowsPrivateRepos build() {
        return new GitHubActionsForkPrWorkflowsPrivateRepos(runWorkflowsFromForkPullRequests, sendWriteTokensToWorkflows, sendSecretsAndVariables, requireApprovalForForkPrWorkflows);
    }
}
