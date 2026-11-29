package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningAnalysis(
        String ref,
        String commitSha,
        String analysisKey,
        String environment,
        @Nullable String category,
        String error,
        Instant createdAt,
        int resultsCount,
        int rulesCount,
        long id,
        String url,
        String sarifId,
        GitHubCodeScanningAnalysisTool tool,
        boolean deletable,
        String warning) {
    private static final String PARAM_COMMIT_SHA = "commitSha";

    public GitHubCodeScanningAnalysis {
        requireNonNull(ref, "ref");
        requireNonNull(commitSha, PARAM_COMMIT_SHA);
        requireMatches(
                requireMaxLength(requireMinLength(commitSha, 40, PARAM_COMMIT_SHA), 64, PARAM_COMMIT_SHA),
                GitHubSchemaPatterns.COMMIT_SHA,
                PARAM_COMMIT_SHA);
        requireNonNull(analysisKey, "analysisKey");
        requireNonNull(environment, "environment");
        requireNonNull(error, "error");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(url, "url");
        requireNonNull(sarifId, "sarifId");
        requireNonNull(tool, "tool");
        requireNonNull(warning, "warning");
    }
}
