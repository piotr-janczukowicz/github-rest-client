package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubReRunJobForWorkflowRunPayload(
        @Nullable Boolean enableDebugLogging, @Nullable Boolean enableDebugger) {}
