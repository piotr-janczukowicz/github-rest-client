package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSecretScanningProviderPatternSetting(
        @Nullable String tokenType, @Nullable GitHubSecretScanningPatternPushProtectionSetting pushProtectionSetting) {}
