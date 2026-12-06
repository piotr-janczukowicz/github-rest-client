package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubActionsPolicyWorkflowPathCondition(
        @Nullable GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath) {}
