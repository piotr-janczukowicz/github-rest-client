package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningAnalysisDeletion(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String nextAnalysisUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String confirmDeleteUrl) {}
