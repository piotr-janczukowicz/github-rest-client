package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubSecretScanningCustomPatternToDelete(
        long patternId, @Nullable OptionalNull<String> customPatternVersion) {}
