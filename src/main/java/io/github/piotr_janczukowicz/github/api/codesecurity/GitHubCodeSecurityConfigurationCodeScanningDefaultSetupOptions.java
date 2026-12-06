package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions(
        @Nullable GitHubCodeScanningRunnerType runnerType,
        @Nullable String runnerLabel) {}
