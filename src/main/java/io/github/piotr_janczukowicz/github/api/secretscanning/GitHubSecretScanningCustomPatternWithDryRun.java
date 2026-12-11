package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubSecretScanningCustomPatternWithDryRun(
        long id,
        String name,
        String pattern,
        String slug,
        GitHubSecretScanningCustomPatternWithDryRunState state,
        boolean pushProtectionEnabled,
        @Nullable String startDelimiter,
        @Nullable String endDelimiter,
        @Nullable List<String> mustMatch,
        @Nullable List<String> mustNotMatch,
        @Nullable String customPatternVersion,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitHubSecretScanningCustomPatternWithDryRunDryRun dryRun) {
    public GitHubSecretScanningCustomPatternWithDryRun {
        requireNonNull(name, "name");
        requireNonNull(pattern, "pattern");
        requireNonNull(slug, "slug");
        requireNonNull(state, "state");
    }
}
