package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubSecretScanningLocationCommit(
        String path,

        int startLine,

        int endLine,

        int startColumn,

        int endColumn,

        String blobSha,
        String blobUrl,
        String commitSha,
        String commitUrl,
        @Nullable String htmlUrl)
        implements GitHubSecretScanningFirstDetectedLocation,
                GitHubPublicMonitoringAlertAttributionCommit,
                GitHubSecretScanningLocationDetails {
    public GitHubSecretScanningLocationCommit {
        requireNonNull(path, "path");
        requireNonNull(blobSha, "blobSha");
        requireNonNull(blobUrl, "blobUrl");
        requireNonNull(commitSha, "commitSha");
        requireNonNull(commitUrl, "commitUrl");
    }
}
