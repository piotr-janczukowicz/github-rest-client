package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubActionsForkPrWorkflowsPrivateReposRequest(
        boolean runWorkflowsFromForkPullRequests,
        @Nullable Boolean sendWriteTokensToWorkflows,
        @Nullable Boolean sendSecretsAndVariables,
        @Nullable Boolean requireApprovalForForkPrWorkflows) {}
