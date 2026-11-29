package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubPublicMonitoringAlertLocation(
        @Nullable String path,
        @Nullable Integer startLine,
        @Nullable Integer endLine,
        @Nullable Integer startColumn,
        @Nullable Integer endColumn,
        @Nullable String blobSha,
        @Nullable String commitSha,
        @Nullable String htmlUrl,
        @Nullable Integer contentNumber,
        @Nullable Long contentId)
        implements GitHubPublicMonitoringAlertAttributionCommit,
                GitHubPublicMonitoringAlertAttributionWikiCommit,
                GitHubPublicMonitoringAlertAttributionIssueTitle,
                GitHubPublicMonitoringAlertAttributionIssueBody,
                GitHubPublicMonitoringAlertAttributionIssueComment,
                GitHubPublicMonitoringAlertAttributionPullRequestTitle,
                GitHubPublicMonitoringAlertAttributionPullRequestBody,
                GitHubPublicMonitoringAlertAttributionPullRequestComment,
                GitHubPublicMonitoringAlertAttributionPullRequestReviewComment,
                GitHubPublicMonitoringAlertAttributionPullRequestReview,
                GitHubPublicMonitoringAlertAttributionDiscussionTitle,
                GitHubPublicMonitoringAlertAttributionDiscussionBody,
                GitHubPublicMonitoringAlertAttributionDiscussionComment {}
