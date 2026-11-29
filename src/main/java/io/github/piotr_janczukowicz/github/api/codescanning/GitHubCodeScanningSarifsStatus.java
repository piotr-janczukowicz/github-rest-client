package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningSarifsStatus(
        @Nullable GitHubCodeScanningSarifsStatusProcessingStatus processingStatus,
        @Nullable String analysesUrl,
        @Nullable List<String> errors) {}
