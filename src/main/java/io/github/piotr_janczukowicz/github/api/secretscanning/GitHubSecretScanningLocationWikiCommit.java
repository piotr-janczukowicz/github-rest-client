package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubSecretScanningLocationWikiCommit(
        String path,

        int startLine,

        int endLine,

        int startColumn,

        int endColumn,

        String blobSha,
        String pageUrl,
        String commitSha,
        String commitUrl)
        implements GitHubSecretScanningFirstDetectedLocation,
                GitHubPublicMonitoringAlertAttributionWikiCommit,
                GitHubSecretScanningLocationDetails {
    public GitHubSecretScanningLocationWikiCommit {
        requireNonNull(path, "path");
        requireNonNull(blobSha, "blobSha");
        requireNonNull(pageUrl, "pageUrl");
        requireNonNull(commitSha, "commitSha");
        requireNonNull(commitUrl, "commitUrl");
    }
}
