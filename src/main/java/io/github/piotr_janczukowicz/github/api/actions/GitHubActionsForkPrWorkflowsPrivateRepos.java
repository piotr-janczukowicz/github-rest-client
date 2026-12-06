package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubActionsForkPrWorkflowsPrivateRepos(
        boolean runWorkflowsFromForkPullRequests,
        boolean sendWriteTokensToWorkflows,
        boolean sendSecretsAndVariables,
        boolean requireApprovalForForkPrWorkflows) {}
