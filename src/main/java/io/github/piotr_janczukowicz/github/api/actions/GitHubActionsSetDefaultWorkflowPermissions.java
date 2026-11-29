package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubActionsSetDefaultWorkflowPermissions(
        @Nullable GitHubActionsDefaultWorkflowPermissions defaultWorkflowPermissions,
        @Nullable Boolean canApprovePullRequestReviews) {}
