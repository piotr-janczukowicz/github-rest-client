package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateRepositorySnapshotPayload(
        int version,
        GitHubSnapshotJob job,
        String sha,
        String ref,
        GitHubSnapshotDetector detector,
        @Nullable Map<String, @Nullable String> metadata,
        @Nullable Map<String, GitHubManifest> manifests,
        Instant scanned) {
    private static final String PARAM_SHA = "sha";

    public GitHubCreateRepositorySnapshotPayload {
        requireNonNull(job, "job");
        requireNonNull(sha, PARAM_SHA);
        requireMaxLength(requireMinLength(sha, 40, PARAM_SHA), 64, PARAM_SHA);
        requireNonNull(ref, "ref");
        requireMatches(ref, GitHubSchemaPatterns.GIT_REF, "ref");
        requireNonNull(detector, "detector");
        metadata = MapUtils.copyWithNullValues(requireSizeAtMost(metadata, 8, "metadata"));
        manifests = MapUtils.copy(manifests);
        requireNonNull(scanned, "scanned");
    }
}
