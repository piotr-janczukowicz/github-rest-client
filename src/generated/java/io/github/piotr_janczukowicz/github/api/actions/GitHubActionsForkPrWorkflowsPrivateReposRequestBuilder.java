package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder {

    private boolean runWorkflowsFromForkPullRequests;
    private Boolean sendWriteTokensToWorkflows;
    private Boolean sendSecretsAndVariables;
    private Boolean requireApprovalForForkPrWorkflows;

    private GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder() {}

    public static GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder builder() {
        return new GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder();
    }

    public static GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder builder(final GitHubActionsForkPrWorkflowsPrivateReposRequest from) {
        return new GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder()
                .runWorkflowsFromForkPullRequests(from.runWorkflowsFromForkPullRequests())
                .sendWriteTokensToWorkflows(from.sendWriteTokensToWorkflows())
                .sendSecretsAndVariables(from.sendSecretsAndVariables())
                .requireApprovalForForkPrWorkflows(from.requireApprovalForForkPrWorkflows());
    }

    public GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder runWorkflowsFromForkPullRequests(final boolean runWorkflowsFromForkPullRequests) {
        this.runWorkflowsFromForkPullRequests = runWorkflowsFromForkPullRequests;
        return this;
    }

    public GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder sendWriteTokensToWorkflows(final Boolean sendWriteTokensToWorkflows) {
        this.sendWriteTokensToWorkflows = sendWriteTokensToWorkflows;
        return this;
    }

    public GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder sendSecretsAndVariables(final Boolean sendSecretsAndVariables) {
        this.sendSecretsAndVariables = sendSecretsAndVariables;
        return this;
    }

    public GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder requireApprovalForForkPrWorkflows(final Boolean requireApprovalForForkPrWorkflows) {
        this.requireApprovalForForkPrWorkflows = requireApprovalForForkPrWorkflows;
        return this;
    }

    public GitHubActionsForkPrWorkflowsPrivateReposRequest build() {
        return new GitHubActionsForkPrWorkflowsPrivateReposRequest(runWorkflowsFromForkPullRequests, sendWriteTokensToWorkflows, sendSecretsAndVariables, requireApprovalForForkPrWorkflows);
    }
}
