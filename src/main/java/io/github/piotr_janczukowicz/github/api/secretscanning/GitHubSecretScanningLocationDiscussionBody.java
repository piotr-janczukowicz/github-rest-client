package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubSecretScanningLocationDiscussionBody(String discussionBodyUrl)
        implements GitHubSecretScanningFirstDetectedLocation,
                GitHubPublicMonitoringAlertAttributionDiscussionBody,
                GitHubSecretScanningLocationDetails {
    public GitHubSecretScanningLocationDiscussionBody {
        requireNonNull(discussionBodyUrl, "discussionBodyUrl");
    }
}
