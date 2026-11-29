package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubUpdateEnterprisePatternConfigsPayload(
        @Nullable OptionalNull<String> patternConfigVersion,
        @Nullable List<GitHubUpdateEnterprisePatternConfigsProviderPatternSetting> providerPatternSettings,
        @Nullable List<GitHubUpdateEnterprisePatternConfigsCustomPatternSetting> customPatternSettings) {
    public GitHubUpdateEnterprisePatternConfigsPayload {
        providerPatternSettings = ListUtils.copy(providerPatternSettings);
        customPatternSettings = ListUtils.copy(customPatternSettings);
    }
}
