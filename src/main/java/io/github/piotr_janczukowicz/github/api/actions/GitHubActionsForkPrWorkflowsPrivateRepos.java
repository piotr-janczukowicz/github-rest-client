package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubActionsForkPrWorkflowsPrivateRepos(
        boolean runWorkflowsFromForkPullRequests,
        boolean sendWriteTokensToWorkflows,
        boolean sendSecretsAndVariables,
        boolean requireApprovalForForkPrWorkflows) {}
