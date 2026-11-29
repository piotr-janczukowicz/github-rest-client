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
public record GitHubUploadSarifPayload(
        String commitSha,
        String ref,
        String sarif,
        @Nullable String checkoutUri,
        @Nullable Instant startedAt,
        @Nullable String toolName,
        @Nullable Boolean validate) {
    private static final String PARAM_COMMIT_SHA = "commitSha";

    public GitHubUploadSarifPayload {
        requireNonNull(commitSha, PARAM_COMMIT_SHA);
        requireMatches(
                requireMaxLength(requireMinLength(commitSha, 40, PARAM_COMMIT_SHA), 64, PARAM_COMMIT_SHA),
                GitHubSchemaPatterns.COMMIT_SHA,
                PARAM_COMMIT_SHA);
        requireNonNull(ref, "ref");
        requireMatches(ref, GitHubSchemaPatterns.CODE_SCANNING_REF, "ref");
        requireNonNull(sarif, "sarif");
    }
}
