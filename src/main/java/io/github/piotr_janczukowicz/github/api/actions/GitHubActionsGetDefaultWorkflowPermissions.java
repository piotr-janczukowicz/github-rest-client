package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubActionsGetDefaultWorkflowPermissions(
        GitHubActionsDefaultWorkflowPermissions defaultWorkflowPermissions, boolean canApprovePullRequestReviews) {
    public GitHubActionsGetDefaultWorkflowPermissions {
        requireNonNull(defaultWorkflowPermissions, "defaultWorkflowPermissions");
    }
}
