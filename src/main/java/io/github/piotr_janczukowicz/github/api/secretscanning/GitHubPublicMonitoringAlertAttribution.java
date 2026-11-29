package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubPublicMonitoringAlertSecretAuthor;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubPublicMonitoringAlertAttribution(
        @Nullable GitHubPublicMonitoringAlertSecretAuthor secretAuthor,
        @Nullable String committerEmail,
        @Nullable GitHubPublicMonitoringAlertAttributionMethod method,
        @Nullable GitHubPublicMonitoringAlertAttributionCommit commit,
        @Nullable GitHubPublicMonitoringAlertAttributionWikiCommit wikiCommit,
        @Nullable GitHubPublicMonitoringAlertAttributionIssueTitle issueTitle,
        @Nullable GitHubPublicMonitoringAlertAttributionIssueBody issueBody,
        @Nullable GitHubPublicMonitoringAlertAttributionIssueComment issueComment,
        @Nullable GitHubPublicMonitoringAlertAttributionPullRequestTitle pullRequestTitle,
        @Nullable GitHubPublicMonitoringAlertAttributionPullRequestBody pullRequestBody,
        @Nullable GitHubPublicMonitoringAlertAttributionPullRequestComment pullRequestComment,
        @Nullable GitHubPublicMonitoringAlertAttributionPullRequestReviewComment pullRequestReviewComment,
        @Nullable GitHubPublicMonitoringAlertAttributionPullRequestReview pullRequestReview,
        @Nullable GitHubPublicMonitoringAlertLocation pullRequestTimelineComment,
        @Nullable GitHubPublicMonitoringAlertAttributionDiscussionTitle discussionTitle,
        @Nullable GitHubPublicMonitoringAlertAttributionDiscussionBody discussionBody,
        @Nullable GitHubPublicMonitoringAlertAttributionDiscussionComment discussionComment,
        @Nullable GitHubPublicMonitoringAlertLocation commitMetadata,
        @Nullable GitHubPublicMonitoringAlertLocation commitComment,
        @Nullable GitHubPublicMonitoringAlertLocation actionsLog,
        @Nullable GitHubPublicMonitoringAlertLocation gistBlob) {}
