package io.github.piotr_janczukowicz.github.api.agentautomations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubAutomationTriggers(
        @Nullable GitHubAutomationIntervalTrigger interval,
        @Nullable GitHubAutomationIssueTrigger issueOpened,
        @Nullable GitHubAutomationIssueLabeledTrigger issueLabeled,
        @Nullable GitHubAutomationWorkflowRunTrigger workflowRun,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestOpened,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestSynchronize,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestMerged,
        @Nullable GitHubAutomationIssueCommentTrigger issueComment,
        @Nullable GitHubAutomationPullRequestCommentTrigger pullRequestComment,
        @Nullable GitHubAutomationDiscussionTrigger discussionOpened,
        @Nullable GitHubAutomationDiscussionTrigger discussionUpdated,
        @Nullable GitHubAutomationDiscussionCommentTrigger discussionComment,
        @Nullable GitHubAutomationIssueAssignedTrigger issueAssigned,
        @Nullable GitHubAutomationPullRequestAssignedTrigger pullRequestAssigned,
        @Nullable GitHubAutomationIssueTrigger subIssueAdded,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestReadyForReview,
        @Nullable GitHubAutomationPullRequestLabeledTrigger pullRequestLabeled,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestMergeConflict,
        @Nullable GitHubAutomationPullRequestReviewSubmittedTrigger pullRequestReviewSubmitted,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestReviewRequested,
        @Nullable GitHubAutomationIssueTrigger issueClosed,
        @Nullable GitHubAutomationIssueTrigger issueReopened,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestClosed,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestReopened,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestConvertedToDraft,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestReviewDismissed,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestReviewThreadResolved,
        @Nullable GitHubAutomationPullRequestTrigger pullRequestReviewThreadUnresolved,
        @Nullable GitHubAutomationCompletedTrigger automationCompleted,
        @Nullable GitHubAutomationFailedTrigger automationFailed,
        @Nullable GitHubAutomationAlertTrigger codeScanningAlert,
        @Nullable GitHubAutomationAlertTrigger secretScanningAlert,
        @Nullable GitHubAutomationAlertTrigger dependabotAlert) {}
