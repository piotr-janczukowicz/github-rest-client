package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateSecretScanningPatternConfigsPayload(
        @Nullable OptionalNull<String> patternConfigVersion,
        @Nullable List<GitHubSecretScanningProviderPatternSetting> providerPatternSettings,
        @Nullable List<GitHubSecretScanningCustomPatternSetting> customPatternSettings) {
    public GitHubUpdateSecretScanningPatternConfigsPayload {
        providerPatternSettings = ListUtils.copy(providerPatternSettings);
        customPatternSettings = ListUtils.copy(customPatternSettings);
    }
}
