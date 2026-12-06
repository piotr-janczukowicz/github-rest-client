package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCodeScanningAnalysisTool(
        @Nullable String name,
        @Nullable String version,
        @Nullable String guid) {}
