package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSecretScanningPatternOverride(
        @Nullable String tokenType,
        @Nullable String customPatternVersion,
        @Nullable String slug,
        @Nullable String displayName,
        @Nullable Integer alertTotal,
        @Nullable Integer alertTotalPercentage,
        @Nullable Integer falsePositives,
        @Nullable Integer falsePositiveRate,
        @Nullable Integer bypassRate,
        @Nullable GitHubSecretScanningCustomPatternPushProtectionSetting defaultSetting,
        @Nullable GitHubSecretScanningPatternPushProtectionSetting enterpriseSetting,
        @Nullable GitHubSecretScanningPatternPushProtectionSetting setting) {}
