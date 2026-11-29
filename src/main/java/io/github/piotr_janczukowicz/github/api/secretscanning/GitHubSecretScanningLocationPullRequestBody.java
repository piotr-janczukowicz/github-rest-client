package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubSecretScanningLocationPullRequestBody(
        String pullRequestBodyUrl, @Nullable String htmlUrl)
        implements GitHubSecretScanningFirstDetectedLocation,
                GitHubPublicMonitoringAlertAttributionPullRequestBody,
                GitHubSecretScanningLocationDetails {
    public GitHubSecretScanningLocationPullRequestBody {
        requireNonNull(pullRequestBodyUrl, "pullRequestBodyUrl");
    }
}
