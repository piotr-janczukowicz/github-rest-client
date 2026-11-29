package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSecretScanningCustomPatternBackfillScan(
        @Nullable String type,
        @Nullable String status,
        @Nullable Instant completedAt,
        @Nullable Instant startedAt,
        @Nullable String patternName,
        @Nullable String patternScope) {}
