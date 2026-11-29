package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSecretScanningScanHistory(
        @Nullable List<GitHubSecretScanningScan> incrementalScans,
        @Nullable List<GitHubSecretScanningScan> patternUpdateScans,
        @Nullable List<GitHubSecretScanningScan> backfillScans,
        @Nullable List<GitHubSecretScanningCustomPatternBackfillScan> customPatternBackfillScans,
        @Nullable List<GitHubSecretScanningScan> genericSecretsBackfillScans) {}
