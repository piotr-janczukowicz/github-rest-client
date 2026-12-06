package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationTriggerPayloadBuilder {

    private GitHubAutomationIntervalTriggerPayload interval;
    private GitHubAutomationIssueTriggerPayload issueOpened;
    private GitHubAutomationIssueLabeledTriggerPayload issueLabeled;
    private GitHubAutomationWorkflowRunTriggerPayload workflowRun;
    private GitHubAutomationPullRequestTriggerPayload pullRequestOpened;
    private GitHubAutomationPullRequestTriggerPayload pullRequestSynchronize;
    private GitHubAutomationPullRequestTriggerPayload pullRequestMerged;
    private GitHubAutomationIssueCommentTriggerPayload issueComment;
    private GitHubAutomationPullRequestCommentTriggerPayload pullRequestComment;
    private GitHubAutomationDiscussionTriggerPayload discussionOpened;
    private GitHubAutomationDiscussionTriggerPayload discussionUpdated;
    private GitHubAutomationDiscussionCommentTriggerPayload discussionComment;
    private GitHubAutomationIssueAssignedTriggerPayload issueAssigned;
    private GitHubAutomationPullRequestAssignedTriggerPayload pullRequestAssigned;
    private GitHubAutomationIssueTriggerPayload subIssueAdded;
    private GitHubAutomationPullRequestTriggerPayload pullRequestReadyForReview;
    private GitHubAutomationPullRequestLabeledTriggerPayload pullRequestLabeled;
    private GitHubAutomationPullRequestTriggerPayload pullRequestMergeConflict;
    private GitHubAutomationPullRequestReviewSubmittedTriggerPayload pullRequestReviewSubmitted;
    private GitHubAutomationPullRequestTriggerPayload pullRequestReviewRequested;
    private GitHubAutomationIssueTriggerPayload issueClosed;
    private GitHubAutomationIssueTriggerPayload issueReopened;
    private GitHubAutomationPullRequestTriggerPayload pullRequestClosed;
    private GitHubAutomationPullRequestTriggerPayload pullRequestReopened;
    private GitHubAutomationPullRequestTriggerPayload pullRequestConvertedToDraft;
    private GitHubAutomationPullRequestTriggerPayload pullRequestReviewDismissed;
    private GitHubAutomationPullRequestTriggerPayload pullRequestReviewThreadResolved;
    private GitHubAutomationPullRequestTriggerPayload pullRequestReviewThreadUnresolved;
    private GitHubAutomationCompletedTriggerPayload automationCompleted;
    private GitHubAutomationFailedTriggerPayload automationFailed;
    private GitHubAutomationAlertTriggerPayload codeScanningAlert;
    private GitHubAutomationAlertTriggerPayload secretScanningAlert;
    private GitHubAutomationAlertTriggerPayload dependabotAlert;

    private GitHubAutomationTriggerPayloadBuilder() {}

    public static GitHubAutomationTriggerPayloadBuilder builder() {
        return new GitHubAutomationTriggerPayloadBuilder();
    }

    public static GitHubAutomationTriggerPayloadBuilder builder(final GitHubAutomationTriggerPayload from) {
        return new GitHubAutomationTriggerPayloadBuilder()
                .interval(from.interval())
                .issueOpened(from.issueOpened())
                .issueLabeled(from.issueLabeled())
                .workflowRun(from.workflowRun())
                .pullRequestOpened(from.pullRequestOpened())
                .pullRequestSynchronize(from.pullRequestSynchronize())
                .pullRequestMerged(from.pullRequestMerged())
                .issueComment(from.issueComment())
                .pullRequestComment(from.pullRequestComment())
                .discussionOpened(from.discussionOpened())
                .discussionUpdated(from.discussionUpdated())
                .discussionComment(from.discussionComment())
                .issueAssigned(from.issueAssigned())
                .pullRequestAssigned(from.pullRequestAssigned())
                .subIssueAdded(from.subIssueAdded())
                .pullRequestReadyForReview(from.pullRequestReadyForReview())
                .pullRequestLabeled(from.pullRequestLabeled())
                .pullRequestMergeConflict(from.pullRequestMergeConflict())
                .pullRequestReviewSubmitted(from.pullRequestReviewSubmitted())
                .pullRequestReviewRequested(from.pullRequestReviewRequested())
                .issueClosed(from.issueClosed())
                .issueReopened(from.issueReopened())
                .pullRequestClosed(from.pullRequestClosed())
                .pullRequestReopened(from.pullRequestReopened())
                .pullRequestConvertedToDraft(from.pullRequestConvertedToDraft())
                .pullRequestReviewDismissed(from.pullRequestReviewDismissed())
                .pullRequestReviewThreadResolved(from.pullRequestReviewThreadResolved())
                .pullRequestReviewThreadUnresolved(from.pullRequestReviewThreadUnresolved())
                .automationCompleted(from.automationCompleted())
                .automationFailed(from.automationFailed())
                .codeScanningAlert(from.codeScanningAlert())
                .secretScanningAlert(from.secretScanningAlert())
                .dependabotAlert(from.dependabotAlert());
    }

    public GitHubAutomationTriggerPayloadBuilder interval(final GitHubAutomationIntervalTriggerPayload interval) {
        this.interval = interval;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder issueOpened(final GitHubAutomationIssueTriggerPayload issueOpened) {
        this.issueOpened = issueOpened;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder issueLabeled(final GitHubAutomationIssueLabeledTriggerPayload issueLabeled) {
        this.issueLabeled = issueLabeled;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder workflowRun(final GitHubAutomationWorkflowRunTriggerPayload workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestOpened(final GitHubAutomationPullRequestTriggerPayload pullRequestOpened) {
        this.pullRequestOpened = pullRequestOpened;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestSynchronize(final GitHubAutomationPullRequestTriggerPayload pullRequestSynchronize) {
        this.pullRequestSynchronize = pullRequestSynchronize;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestMerged(final GitHubAutomationPullRequestTriggerPayload pullRequestMerged) {
        this.pullRequestMerged = pullRequestMerged;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder issueComment(final GitHubAutomationIssueCommentTriggerPayload issueComment) {
        this.issueComment = issueComment;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestComment(final GitHubAutomationPullRequestCommentTriggerPayload pullRequestComment) {
        this.pullRequestComment = pullRequestComment;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder discussionOpened(final GitHubAutomationDiscussionTriggerPayload discussionOpened) {
        this.discussionOpened = discussionOpened;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder discussionUpdated(final GitHubAutomationDiscussionTriggerPayload discussionUpdated) {
        this.discussionUpdated = discussionUpdated;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder discussionComment(final GitHubAutomationDiscussionCommentTriggerPayload discussionComment) {
        this.discussionComment = discussionComment;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder issueAssigned(final GitHubAutomationIssueAssignedTriggerPayload issueAssigned) {
        this.issueAssigned = issueAssigned;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestAssigned(final GitHubAutomationPullRequestAssignedTriggerPayload pullRequestAssigned) {
        this.pullRequestAssigned = pullRequestAssigned;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder subIssueAdded(final GitHubAutomationIssueTriggerPayload subIssueAdded) {
        this.subIssueAdded = subIssueAdded;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestReadyForReview(final GitHubAutomationPullRequestTriggerPayload pullRequestReadyForReview) {
        this.pullRequestReadyForReview = pullRequestReadyForReview;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestLabeled(final GitHubAutomationPullRequestLabeledTriggerPayload pullRequestLabeled) {
        this.pullRequestLabeled = pullRequestLabeled;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestMergeConflict(final GitHubAutomationPullRequestTriggerPayload pullRequestMergeConflict) {
        this.pullRequestMergeConflict = pullRequestMergeConflict;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestReviewSubmitted(final GitHubAutomationPullRequestReviewSubmittedTriggerPayload pullRequestReviewSubmitted) {
        this.pullRequestReviewSubmitted = pullRequestReviewSubmitted;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestReviewRequested(final GitHubAutomationPullRequestTriggerPayload pullRequestReviewRequested) {
        this.pullRequestReviewRequested = pullRequestReviewRequested;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder issueClosed(final GitHubAutomationIssueTriggerPayload issueClosed) {
        this.issueClosed = issueClosed;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder issueReopened(final GitHubAutomationIssueTriggerPayload issueReopened) {
        this.issueReopened = issueReopened;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestClosed(final GitHubAutomationPullRequestTriggerPayload pullRequestClosed) {
        this.pullRequestClosed = pullRequestClosed;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestReopened(final GitHubAutomationPullRequestTriggerPayload pullRequestReopened) {
        this.pullRequestReopened = pullRequestReopened;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestConvertedToDraft(final GitHubAutomationPullRequestTriggerPayload pullRequestConvertedToDraft) {
        this.pullRequestConvertedToDraft = pullRequestConvertedToDraft;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestReviewDismissed(final GitHubAutomationPullRequestTriggerPayload pullRequestReviewDismissed) {
        this.pullRequestReviewDismissed = pullRequestReviewDismissed;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestReviewThreadResolved(final GitHubAutomationPullRequestTriggerPayload pullRequestReviewThreadResolved) {
        this.pullRequestReviewThreadResolved = pullRequestReviewThreadResolved;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder pullRequestReviewThreadUnresolved(final GitHubAutomationPullRequestTriggerPayload pullRequestReviewThreadUnresolved) {
        this.pullRequestReviewThreadUnresolved = pullRequestReviewThreadUnresolved;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder automationCompleted(final GitHubAutomationCompletedTriggerPayload automationCompleted) {
        this.automationCompleted = automationCompleted;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder automationFailed(final GitHubAutomationFailedTriggerPayload automationFailed) {
        this.automationFailed = automationFailed;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder codeScanningAlert(final GitHubAutomationAlertTriggerPayload codeScanningAlert) {
        this.codeScanningAlert = codeScanningAlert;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder secretScanningAlert(final GitHubAutomationAlertTriggerPayload secretScanningAlert) {
        this.secretScanningAlert = secretScanningAlert;
        return this;
    }

    public GitHubAutomationTriggerPayloadBuilder dependabotAlert(final GitHubAutomationAlertTriggerPayload dependabotAlert) {
        this.dependabotAlert = dependabotAlert;
        return this;
    }

    public GitHubAutomationTriggerPayload build() {
        return new GitHubAutomationTriggerPayload(interval, issueOpened, issueLabeled, workflowRun, pullRequestOpened, pullRequestSynchronize, pullRequestMerged, issueComment, pullRequestComment, discussionOpened, discussionUpdated, discussionComment, issueAssigned, pullRequestAssigned, subIssueAdded, pullRequestReadyForReview, pullRequestLabeled, pullRequestMergeConflict, pullRequestReviewSubmitted, pullRequestReviewRequested, issueClosed, issueReopened, pullRequestClosed, pullRequestReopened, pullRequestConvertedToDraft, pullRequestReviewDismissed, pullRequestReviewThreadResolved, pullRequestReviewThreadUnresolved, automationCompleted, automationFailed, codeScanningAlert, secretScanningAlert, dependabotAlert);
    }
}
