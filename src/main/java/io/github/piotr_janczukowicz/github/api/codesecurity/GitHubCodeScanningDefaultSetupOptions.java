package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCodeScanningDefaultSetupOptions(
        @Nullable GitHubCodeScanningRunnerType runnerType,
        @Nullable OptionalNull<String> runnerLabel) {}
