package io.github.piotr_janczukowicz.github.api.agentautomations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubAutomationTriggerPayload(
        @Nullable GitHubAutomationIntervalTriggerPayload interval,
        @Nullable GitHubAutomationIssueTriggerPayload issueOpened,
        @Nullable GitHubAutomationIssueLabeledTriggerPayload issueLabeled,
        @Nullable GitHubAutomationWorkflowRunTriggerPayload workflowRun,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestOpened,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestSynchronize,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestMerged,
        @Nullable GitHubAutomationIssueCommentTriggerPayload issueComment,
        @Nullable GitHubAutomationPullRequestCommentTriggerPayload pullRequestComment,
        @Nullable GitHubAutomationDiscussionTriggerPayload discussionOpened,
        @Nullable GitHubAutomationDiscussionTriggerPayload discussionUpdated,
        @Nullable GitHubAutomationDiscussionCommentTriggerPayload discussionComment,
        @Nullable GitHubAutomationIssueAssignedTriggerPayload issueAssigned,
        @Nullable GitHubAutomationPullRequestAssignedTriggerPayload pullRequestAssigned,
        @Nullable GitHubAutomationIssueTriggerPayload subIssueAdded,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestReadyForReview,
        @Nullable GitHubAutomationPullRequestLabeledTriggerPayload pullRequestLabeled,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestMergeConflict,
        @Nullable GitHubAutomationPullRequestReviewSubmittedTriggerPayload pullRequestReviewSubmitted,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestReviewRequested,
        @Nullable GitHubAutomationIssueTriggerPayload issueClosed,
        @Nullable GitHubAutomationIssueTriggerPayload issueReopened,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestClosed,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestReopened,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestConvertedToDraft,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestReviewDismissed,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestReviewThreadResolved,
        @Nullable GitHubAutomationPullRequestTriggerPayload pullRequestReviewThreadUnresolved,
        @Nullable GitHubAutomationCompletedTriggerPayload automationCompleted,
        @Nullable GitHubAutomationFailedTriggerPayload automationFailed,
        @Nullable GitHubAutomationAlertTriggerPayload codeScanningAlert,
        @Nullable GitHubAutomationAlertTriggerPayload secretScanningAlert,
        @Nullable GitHubAutomationAlertTriggerPayload dependabotAlert) {}
