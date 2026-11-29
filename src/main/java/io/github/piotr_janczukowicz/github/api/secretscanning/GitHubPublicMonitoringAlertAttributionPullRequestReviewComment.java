package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubSecretScanningLocationPullRequestReviewComment.class),
    @JsonSubTypes.Type(GitHubPublicMonitoringAlertLocation.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubPublicMonitoringAlertLocation.class)
@Flavors(GitHubFlavor.GHEC)
public sealed interface GitHubPublicMonitoringAlertAttributionPullRequestReviewComment
        permits GitHubSecretScanningLocationPullRequestReviewComment, GitHubPublicMonitoringAlertLocation {}
