package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSecretScanningProviderPatternSetting(
        @Nullable String tokenType, @Nullable GitHubSecretScanningPatternPushProtectionSetting pushProtectionSetting) {}
