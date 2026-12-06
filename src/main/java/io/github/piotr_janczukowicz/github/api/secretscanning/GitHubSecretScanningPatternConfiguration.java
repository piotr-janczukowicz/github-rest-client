package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSecretScanningPatternConfiguration(
        @Nullable String patternConfigVersion,
        @Nullable List<GitHubSecretScanningPatternOverride> providerPatternOverrides,
        @Nullable List<GitHubSecretScanningPatternOverride> customPatternOverrides) {}
