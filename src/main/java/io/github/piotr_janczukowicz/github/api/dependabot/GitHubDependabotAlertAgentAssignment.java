package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDependabotAlertAgentAssignment(
        @Nullable String customInstructions,
        @Nullable String customAgent,
        @Nullable String model) {}
