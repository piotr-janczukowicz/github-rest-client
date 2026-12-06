package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationTriggersBuilder {

    private GitHubAutomationIntervalTrigger interval;
    private GitHubAutomationIssueTrigger issueOpened;
    private GitHubAutomationIssueLabeledTrigger issueLabeled;
    private GitHubAutomationWorkflowRunTrigger workflowRun;
    private GitHubAutomationPullRequestTrigger pullRequestOpened;
    private GitHubAutomationPullRequestTrigger pullRequestSynchronize;
    private GitHubAutomationPullRequestTrigger pullRequestMerged;
    private GitHubAutomationIssueCommentTrigger issueComment;
    private GitHubAutomationPullRequestCommentTrigger pullRequestComment;
    private GitHubAutomationDiscussionTrigger discussionOpened;
    private GitHubAutomationDiscussionTrigger discussionUpdated;
    private GitHubAutomationDiscussionCommentTrigger discussionComment;
    private GitHubAutomationIssueAssignedTrigger issueAssigned;
    private GitHubAutomationPullRequestAssignedTrigger pullRequestAssigned;
    private GitHubAutomationIssueTrigger subIssueAdded;
    private GitHubAutomationPullRequestTrigger pullRequestReadyForReview;
    private GitHubAutomationPullRequestLabeledTrigger pullRequestLabeled;
    private GitHubAutomationPullRequestTrigger pullRequestMergeConflict;
    private GitHubAutomationPullRequestReviewSubmittedTrigger pullRequestReviewSubmitted;
    private GitHubAutomationPullRequestTrigger pullRequestReviewRequested;
    private GitHubAutomationIssueTrigger issueClosed;
    private GitHubAutomationIssueTrigger issueReopened;
    private GitHubAutomationPullRequestTrigger pullRequestClosed;
    private GitHubAutomationPullRequestTrigger pullRequestReopened;
    private GitHubAutomationPullRequestTrigger pullRequestConvertedToDraft;
    private GitHubAutomationPullRequestTrigger pullRequestReviewDismissed;
    private GitHubAutomationPullRequestTrigger pullRequestReviewThreadResolved;
    private GitHubAutomationPullRequestTrigger pullRequestReviewThreadUnresolved;
    private GitHubAutomationCompletedTrigger automationCompleted;
    private GitHubAutomationFailedTrigger automationFailed;
    private GitHubAutomationAlertTrigger codeScanningAlert;
    private GitHubAutomationAlertTrigger secretScanningAlert;
    private GitHubAutomationAlertTrigger dependabotAlert;

    private GitHubAutomationTriggersBuilder() {}

    public static GitHubAutomationTriggersBuilder builder() {
        return new GitHubAutomationTriggersBuilder();
    }

    public static GitHubAutomationTriggersBuilder builder(final GitHubAutomationTriggers from) {
        return new GitHubAutomationTriggersBuilder()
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

    public GitHubAutomationTriggersBuilder interval(final GitHubAutomationIntervalTrigger interval) {
        this.interval = interval;
        return this;
    }

    public GitHubAutomationTriggersBuilder issueOpened(final GitHubAutomationIssueTrigger issueOpened) {
        this.issueOpened = issueOpened;
        return this;
    }

    public GitHubAutomationTriggersBuilder issueLabeled(final GitHubAutomationIssueLabeledTrigger issueLabeled) {
        this.issueLabeled = issueLabeled;
        return this;
    }

    public GitHubAutomationTriggersBuilder workflowRun(final GitHubAutomationWorkflowRunTrigger workflowRun) {
        this.workflowRun = workflowRun;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestOpened(final GitHubAutomationPullRequestTrigger pullRequestOpened) {
        this.pullRequestOpened = pullRequestOpened;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestSynchronize(final GitHubAutomationPullRequestTrigger pullRequestSynchronize) {
        this.pullRequestSynchronize = pullRequestSynchronize;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestMerged(final GitHubAutomationPullRequestTrigger pullRequestMerged) {
        this.pullRequestMerged = pullRequestMerged;
        return this;
    }

    public GitHubAutomationTriggersBuilder issueComment(final GitHubAutomationIssueCommentTrigger issueComment) {
        this.issueComment = issueComment;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestComment(final GitHubAutomationPullRequestCommentTrigger pullRequestComment) {
        this.pullRequestComment = pullRequestComment;
        return this;
    }

    public GitHubAutomationTriggersBuilder discussionOpened(final GitHubAutomationDiscussionTrigger discussionOpened) {
        this.discussionOpened = discussionOpened;
        return this;
    }

    public GitHubAutomationTriggersBuilder discussionUpdated(final GitHubAutomationDiscussionTrigger discussionUpdated) {
        this.discussionUpdated = discussionUpdated;
        return this;
    }

    public GitHubAutomationTriggersBuilder discussionComment(final GitHubAutomationDiscussionCommentTrigger discussionComment) {
        this.discussionComment = discussionComment;
        return this;
    }

    public GitHubAutomationTriggersBuilder issueAssigned(final GitHubAutomationIssueAssignedTrigger issueAssigned) {
        this.issueAssigned = issueAssigned;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestAssigned(final GitHubAutomationPullRequestAssignedTrigger pullRequestAssigned) {
        this.pullRequestAssigned = pullRequestAssigned;
        return this;
    }

    public GitHubAutomationTriggersBuilder subIssueAdded(final GitHubAutomationIssueTrigger subIssueAdded) {
        this.subIssueAdded = subIssueAdded;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestReadyForReview(final GitHubAutomationPullRequestTrigger pullRequestReadyForReview) {
        this.pullRequestReadyForReview = pullRequestReadyForReview;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestLabeled(final GitHubAutomationPullRequestLabeledTrigger pullRequestLabeled) {
        this.pullRequestLabeled = pullRequestLabeled;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestMergeConflict(final GitHubAutomationPullRequestTrigger pullRequestMergeConflict) {
        this.pullRequestMergeConflict = pullRequestMergeConflict;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestReviewSubmitted(final GitHubAutomationPullRequestReviewSubmittedTrigger pullRequestReviewSubmitted) {
        this.pullRequestReviewSubmitted = pullRequestReviewSubmitted;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestReviewRequested(final GitHubAutomationPullRequestTrigger pullRequestReviewRequested) {
        this.pullRequestReviewRequested = pullRequestReviewRequested;
        return this;
    }

    public GitHubAutomationTriggersBuilder issueClosed(final GitHubAutomationIssueTrigger issueClosed) {
        this.issueClosed = issueClosed;
        return this;
    }

    public GitHubAutomationTriggersBuilder issueReopened(final GitHubAutomationIssueTrigger issueReopened) {
        this.issueReopened = issueReopened;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestClosed(final GitHubAutomationPullRequestTrigger pullRequestClosed) {
        this.pullRequestClosed = pullRequestClosed;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestReopened(final GitHubAutomationPullRequestTrigger pullRequestReopened) {
        this.pullRequestReopened = pullRequestReopened;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestConvertedToDraft(final GitHubAutomationPullRequestTrigger pullRequestConvertedToDraft) {
        this.pullRequestConvertedToDraft = pullRequestConvertedToDraft;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestReviewDismissed(final GitHubAutomationPullRequestTrigger pullRequestReviewDismissed) {
        this.pullRequestReviewDismissed = pullRequestReviewDismissed;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestReviewThreadResolved(final GitHubAutomationPullRequestTrigger pullRequestReviewThreadResolved) {
        this.pullRequestReviewThreadResolved = pullRequestReviewThreadResolved;
        return this;
    }

    public GitHubAutomationTriggersBuilder pullRequestReviewThreadUnresolved(final GitHubAutomationPullRequestTrigger pullRequestReviewThreadUnresolved) {
        this.pullRequestReviewThreadUnresolved = pullRequestReviewThreadUnresolved;
        return this;
    }

    public GitHubAutomationTriggersBuilder automationCompleted(final GitHubAutomationCompletedTrigger automationCompleted) {
        this.automationCompleted = automationCompleted;
        return this;
    }

    public GitHubAutomationTriggersBuilder automationFailed(final GitHubAutomationFailedTrigger automationFailed) {
        this.automationFailed = automationFailed;
        return this;
    }

    public GitHubAutomationTriggersBuilder codeScanningAlert(final GitHubAutomationAlertTrigger codeScanningAlert) {
        this.codeScanningAlert = codeScanningAlert;
        return this;
    }

    public GitHubAutomationTriggersBuilder secretScanningAlert(final GitHubAutomationAlertTrigger secretScanningAlert) {
        this.secretScanningAlert = secretScanningAlert;
        return this;
    }

    public GitHubAutomationTriggersBuilder dependabotAlert(final GitHubAutomationAlertTrigger dependabotAlert) {
        this.dependabotAlert = dependabotAlert;
        return this;
    }

    public GitHubAutomationTriggers build() {
        return new GitHubAutomationTriggers(interval, issueOpened, issueLabeled, workflowRun, pullRequestOpened, pullRequestSynchronize, pullRequestMerged, issueComment, pullRequestComment, discussionOpened, discussionUpdated, discussionComment, issueAssigned, pullRequestAssigned, subIssueAdded, pullRequestReadyForReview, pullRequestLabeled, pullRequestMergeConflict, pullRequestReviewSubmitted, pullRequestReviewRequested, issueClosed, issueReopened, pullRequestClosed, pullRequestReopened, pullRequestConvertedToDraft, pullRequestReviewDismissed, pullRequestReviewThreadResolved, pullRequestReviewThreadUnresolved, automationCompleted, automationFailed, codeScanningAlert, secretScanningAlert, dependabotAlert);
    }
}
