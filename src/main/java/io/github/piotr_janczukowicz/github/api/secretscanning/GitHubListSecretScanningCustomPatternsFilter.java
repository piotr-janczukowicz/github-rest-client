package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
@RecordBuilder
public record GitHubListSecretScanningCustomPatternsFilter(
        @Nullable GitHubSecretScanningCustomPatternState state,
        @Nullable GitHubSecretScanningCustomPatternPushProtection pushProtection,
        @Nullable GitHubSecretScanningCustomPatternSort sort,
        @Nullable GitHubDirection direction) {
    public static GitHubListSecretScanningCustomPatternsFilter empty() {
        return GitHubListSecretScanningCustomPatternsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("state", state, GitHubSecretScanningCustomPatternState::value)
                .value("push_protection", pushProtection, GitHubSecretScanningCustomPatternPushProtection::value)
                .value("sort", sort, GitHubSecretScanningCustomPatternSort::value)
                .value("direction", direction, GitHubDirection::value)
                .build();
    }
}
