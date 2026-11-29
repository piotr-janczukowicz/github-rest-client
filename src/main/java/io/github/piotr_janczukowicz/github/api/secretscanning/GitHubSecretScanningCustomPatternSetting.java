package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSecretScanningCustomPatternSetting(
        @Nullable String tokenType,
        @Nullable OptionalNull<String> customPatternVersion,
        @Nullable GitHubSecretScanningCustomPatternPushProtectionSetting pushProtectionSetting) {}
