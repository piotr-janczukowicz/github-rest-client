package io.github.piotr_janczukowicz.github.api.agentautomations;

import java.time.Instant;
import java.util.List;

public final class AgentAutomationsCatalogFixtures {

    private AgentAutomationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAttachAutomationTagPayload attachAutomationTagPayload() {
        return GitHubAttachAutomationTagPayloadBuilder.builder()
                .expectedTagMembershipVersion("expected_tag_membership_version")
                .build();
    }

    public static GitHubAutomationAlertTrigger automationAlertTrigger() {
        return GitHubAutomationAlertTriggerBuilder.builder()
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationAlertTriggerPayload automationAlertTriggerPayload() {
        return GitHubAutomationAlertTriggerPayloadBuilder.builder()
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationCompletedTrigger automationCompletedTrigger() {
        return GitHubAutomationCompletedTriggerBuilder.builder()
                .automationIds(List.of("automation_id"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationCompletedTriggerPayload automationCompletedTriggerPayload() {
        return GitHubAutomationCompletedTriggerPayloadBuilder.builder()
                .automationIds(List.of("automation_id"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationConfiguration automationConfiguration() {
        return GitHubAutomationConfigurationBuilder.builder()
                .automationsEnabled(true)
                .canManageAutomations(true)
                .allowReadAccessTriggers(true)
                .requireTriggerScopedWrites(true)
                .build();
    }

    public static GitHubAutomationDiscussionCommentTrigger automationDiscussionCommentTrigger() {
        return GitHubAutomationDiscussionCommentTriggerBuilder.builder()
                .commentTypes(List.of(GitHubAutomationDiscussionCommentCommentType.COMMENT))
                .categories(List.of("category"))
                .bodySubstring("body_substring")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationDiscussionCommentTriggerPayload automationDiscussionCommentTriggerPayload() {
        return GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder()
                .commentTypes(List.of(GitHubAutomationDiscussionCommentCommentTypeInput.COMMENT))
                .categories(List.of("category"))
                .bodySubstring("body_substring")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationDiscussionTrigger automationDiscussionTrigger() {
        return GitHubAutomationDiscussionTriggerBuilder.builder()
                .categories(List.of("category"))
                .bodySubstring("body_substring")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationDiscussionTriggerPayload automationDiscussionTriggerPayload() {
        return GitHubAutomationDiscussionTriggerPayloadBuilder.builder()
                .categories(List.of("category"))
                .bodySubstring("body_substring")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationFailedTrigger automationFailedTrigger() {
        return GitHubAutomationFailedTriggerBuilder.builder()
                .automationIds(List.of("automation_id"))
                .reasons(List.of(GitHubAutomationFailedReason.REPORTED))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationFailedTriggerPayload automationFailedTriggerPayload() {
        return GitHubAutomationFailedTriggerPayloadBuilder.builder()
                .automationIds(List.of("automation_id"))
                .reasons(List.of(GitHubAutomationFailedReasonInput.REPORTED))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIntervalTrigger automationIntervalTrigger() {
        return GitHubAutomationIntervalTriggerBuilder.builder()
                .cadence(List.of(GitHubAutomationIntervalCadence.HOURLY))
                .hourUtc(1)
                .dayOfWeek(1)
                .minuteUtc(GitHubAutomationMinuteUtc.ZERO)
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIntervalTriggerPayload automationIntervalTriggerPayload() {
        return GitHubAutomationIntervalTriggerPayloadBuilder.builder()
                .cadence(List.of(GitHubAutomationIntervalCadenceInput.HOURLY))
                .hourUtc(1)
                .dayOfWeek(1)
                .minuteUtc(GitHubAutomationMinuteUtc.ZERO)
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIssueAssignedTrigger automationIssueAssignedTrigger() {
        return GitHubAutomationIssueAssignedTriggerBuilder.builder()
                .query("query")
                .assignees(List.of("assignee"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIssueAssignedTriggerPayload automationIssueAssignedTriggerPayload() {
        return GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder()
                .query("query")
                .assignees(List.of("assignee"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIssueCommentTrigger automationIssueCommentTrigger() {
        return GitHubAutomationIssueCommentTriggerBuilder.builder()
                .query("query")
                .bodySubstring("body_substring")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIssueCommentTriggerPayload automationIssueCommentTriggerPayload() {
        return GitHubAutomationIssueCommentTriggerPayloadBuilder.builder()
                .query("query")
                .bodySubstring("body_substring")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIssueLabeledTrigger automationIssueLabeledTrigger() {
        return GitHubAutomationIssueLabeledTriggerBuilder.builder()
                .query("query")
                .labels(List.of("label"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIssueLabeledTriggerPayload automationIssueLabeledTriggerPayload() {
        return GitHubAutomationIssueLabeledTriggerPayloadBuilder.builder()
                .query("query")
                .labels(List.of("label"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIssueTrigger automationIssueTrigger() {
        return GitHubAutomationIssueTriggerBuilder.builder()
                .query("query")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationIssueTriggerPayload automationIssueTriggerPayload() {
        return GitHubAutomationIssueTriggerPayloadBuilder.builder()
                .query("query")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestAssignedTrigger automationPullRequestAssignedTrigger() {
        return GitHubAutomationPullRequestAssignedTriggerBuilder.builder()
                .query("query")
                .paths(List.of("path"))
                .assignees(List.of("assignee"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestAssignedTriggerPayload automationPullRequestAssignedTriggerPayload() {
        return GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder()
                .query("query")
                .paths(List.of("path"))
                .assignees(List.of("assignee"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestCommentTrigger automationPullRequestCommentTrigger() {
        return GitHubAutomationPullRequestCommentTriggerBuilder.builder()
                .commentTypes(List.of(GitHubAutomationPullRequestCommentCommentType.TIMELINE_COMMENT))
                .query("query")
                .paths(List.of("path"))
                .bodySubstring("body_substring")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestCommentTriggerPayload automationPullRequestCommentTriggerPayload() {
        return GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder()
                .commentTypes(List.of(GitHubAutomationPullRequestCommentCommentTypeInput.TIMELINE_COMMENT))
                .query("query")
                .paths(List.of("path"))
                .bodySubstring("body_substring")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestLabeledTrigger automationPullRequestLabeledTrigger() {
        return GitHubAutomationPullRequestLabeledTriggerBuilder.builder()
                .query("query")
                .paths(List.of("path"))
                .labels(List.of("label"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestLabeledTriggerPayload automationPullRequestLabeledTriggerPayload() {
        return GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder()
                .query("query")
                .paths(List.of("path"))
                .labels(List.of("label"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestReviewSubmittedTrigger automationPullRequestReviewSubmittedTrigger() {
        return GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder()
                .query("query")
                .paths(List.of("path"))
                .states(List.of(GitHubAutomationPullRequestReviewSubmittedState.APPROVED))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestReviewSubmittedTriggerPayload
            automationPullRequestReviewSubmittedTriggerPayload() {
        return GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder()
                .query("query")
                .paths(List.of("path"))
                .states(List.of(GitHubAutomationPullRequestReviewSubmittedStateInput.APPROVED))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestTrigger automationPullRequestTrigger() {
        return GitHubAutomationPullRequestTriggerBuilder.builder()
                .query("query")
                .paths(List.of("path"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationPullRequestTriggerPayload automationPullRequestTriggerPayload() {
        return GitHubAutomationPullRequestTriggerPayloadBuilder.builder()
                .query("query")
                .paths(List.of("path"))
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationTag automationTag() {
        return GitHubAutomationTagBuilder.builder()
                .id("id")
                .name("name")
                .description("description")
                .version("version")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubAutomationTagMembership automationTagMembership() {
        return GitHubAutomationTagMembershipBuilder.builder()
                .automationId("automation_id")
                .tagIds(List.of("tag_id"))
                .unavailableTagIds(List.of("unavailable_tag_id"))
                .version("version")
                .build();
    }

    public static GitHubAutomationTriggerPayload automationTriggerPayload() {
        return GitHubAutomationTriggerPayloadBuilder.builder()
                .interval(automationIntervalTriggerPayload())
                .issueOpened(automationIssueTriggerPayload())
                .issueLabeled(automationIssueLabeledTriggerPayload())
                .workflowRun(automationWorkflowRunTriggerPayload())
                .pullRequestOpened(automationPullRequestTriggerPayload())
                .pullRequestSynchronize(automationPullRequestTriggerPayload())
                .pullRequestMerged(automationPullRequestTriggerPayload())
                .issueComment(automationIssueCommentTriggerPayload())
                .pullRequestComment(automationPullRequestCommentTriggerPayload())
                .discussionOpened(automationDiscussionTriggerPayload())
                .discussionUpdated(automationDiscussionTriggerPayload())
                .discussionComment(automationDiscussionCommentTriggerPayload())
                .issueAssigned(automationIssueAssignedTriggerPayload())
                .pullRequestAssigned(automationPullRequestAssignedTriggerPayload())
                .subIssueAdded(automationIssueTriggerPayload())
                .pullRequestReadyForReview(automationPullRequestTriggerPayload())
                .pullRequestLabeled(automationPullRequestLabeledTriggerPayload())
                .pullRequestMergeConflict(automationPullRequestTriggerPayload())
                .pullRequestReviewSubmitted(automationPullRequestReviewSubmittedTriggerPayload())
                .pullRequestReviewRequested(automationPullRequestTriggerPayload())
                .issueClosed(automationIssueTriggerPayload())
                .issueReopened(automationIssueTriggerPayload())
                .pullRequestClosed(automationPullRequestTriggerPayload())
                .pullRequestReopened(automationPullRequestTriggerPayload())
                .pullRequestConvertedToDraft(automationPullRequestTriggerPayload())
                .pullRequestReviewDismissed(automationPullRequestTriggerPayload())
                .pullRequestReviewThreadResolved(automationPullRequestTriggerPayload())
                .pullRequestReviewThreadUnresolved(automationPullRequestTriggerPayload())
                .automationCompleted(automationCompletedTriggerPayload())
                .automationFailed(automationFailedTriggerPayload())
                .codeScanningAlert(automationAlertTriggerPayload())
                .secretScanningAlert(automationAlertTriggerPayload())
                .dependabotAlert(automationAlertTriggerPayload())
                .build();
    }

    public static GitHubAutomationTriggers automationTriggers() {
        return GitHubAutomationTriggersBuilder.builder()
                .interval(automationIntervalTrigger())
                .issueOpened(automationIssueTrigger())
                .issueLabeled(automationIssueLabeledTrigger())
                .workflowRun(automationWorkflowRunTrigger())
                .pullRequestOpened(automationPullRequestTrigger())
                .pullRequestSynchronize(automationPullRequestTrigger())
                .pullRequestMerged(automationPullRequestTrigger())
                .issueComment(automationIssueCommentTrigger())
                .pullRequestComment(automationPullRequestCommentTrigger())
                .discussionOpened(automationDiscussionTrigger())
                .discussionUpdated(automationDiscussionTrigger())
                .discussionComment(automationDiscussionCommentTrigger())
                .issueAssigned(automationIssueAssignedTrigger())
                .pullRequestAssigned(automationPullRequestAssignedTrigger())
                .subIssueAdded(automationIssueTrigger())
                .pullRequestReadyForReview(automationPullRequestTrigger())
                .pullRequestLabeled(automationPullRequestLabeledTrigger())
                .pullRequestMergeConflict(automationPullRequestTrigger())
                .pullRequestReviewSubmitted(automationPullRequestReviewSubmittedTrigger())
                .pullRequestReviewRequested(automationPullRequestTrigger())
                .issueClosed(automationIssueTrigger())
                .issueReopened(automationIssueTrigger())
                .pullRequestClosed(automationPullRequestTrigger())
                .pullRequestReopened(automationPullRequestTrigger())
                .pullRequestConvertedToDraft(automationPullRequestTrigger())
                .pullRequestReviewDismissed(automationPullRequestTrigger())
                .pullRequestReviewThreadResolved(automationPullRequestTrigger())
                .pullRequestReviewThreadUnresolved(automationPullRequestTrigger())
                .automationCompleted(automationCompletedTrigger())
                .automationFailed(automationFailedTrigger())
                .codeScanningAlert(automationAlertTrigger())
                .secretScanningAlert(automationAlertTrigger())
                .dependabotAlert(automationAlertTrigger())
                .build();
    }

    public static GitHubAutomationWorkflowRunTrigger automationWorkflowRunTrigger() {
        return GitHubAutomationWorkflowRunTriggerBuilder.builder()
                .workflows(List.of("workflow"))
                .conclusions(List.of(GitHubAutomationWorkflowRunConclusion.FAILURE))
                .query("query")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubAutomationWorkflowRunTriggerPayload automationWorkflowRunTriggerPayload() {
        return GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder()
                .workflows(List.of("workflow"))
                .conclusions(List.of(GitHubAutomationWorkflowRunConclusionInput.FAILURE))
                .query("query")
                .writeScope(GitHubAutomationWriteScope.TRIGGER)
                .allowCopilotTriggers(true)
                .build();
    }

    public static GitHubCreateRepoAutomationPayload createRepoAutomationPayload() {
        return GitHubCreateRepoAutomationPayloadBuilder.builder()
                .name("name")
                .triggers(automationTriggerPayload())
                .prompt("prompt")
                .model("model")
                .reasoningEffort(GitHubAutomationReasoningEffort.EMPTY)
                .tools(List.of("tool"))
                .enabled(true)
                .type(GitHubCreateRepoAutomationType.PERSONAL)
                .requireActorWritePermission(true)
                .continuousHistory(true)
                .build();
    }

    public static GitHubCreateRepoAutomationResponse createRepoAutomationResponse() {
        return GitHubCreateRepoAutomationResponseBuilder.builder()
                .id("id")
                .tagIds(List.of("tag_id"))
                .unavailableTagIds(List.of("unavailable_tag_id"))
                .tagMembershipVersion("tag_membership_version")
                .name("name")
                .enabled(true)
                .type(GitHubAutomationType.PERSONAL)
                .requireActorWritePermission(true)
                .continuousHistory(true)
                .triggers(automationTriggers())
                .prompt("prompt")
                .tools(List.of("tool"))
                .model("model")
                .reasoningEffort("reasoning_effort")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(createRepoAutomationResponseCreatedBy())
                .build();
    }

    public static GitHubCreateRepoAutomationResponseCreatedBy createRepoAutomationResponseCreatedBy() {
        return GitHubCreateRepoAutomationResponseCreatedByBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubCreateRepoAutomationTagPayload createRepoAutomationTagPayload() {
        return GitHubCreateRepoAutomationTagPayloadBuilder.builder()
                .name("name")
                .description("description")
                .idempotencyKey("idempotency_key")
                .build();
    }

    public static GitHubCreateRepoAutomationTaskPayload createRepoAutomationTaskPayload() {
        return GitHubCreateRepoAutomationTaskPayloadBuilder.builder()
                .event(GitHubCreateRepoAutomationTaskEvent.MANUAL)
                .context("context")
                .build();
    }

    public static GitHubCreateRepoAutomationTaskResponse createRepoAutomationTaskResponse() {
        return GitHubCreateRepoAutomationTaskResponseBuilder.builder()
                .taskId("task_id")
                .automationId("automation_id")
                .event(GitHubCreateRepoAutomationTaskResponseEvent.MANUAL)
                .build();
    }

    public static GitHubDeleteRepoAutomationTagFilter deleteRepoAutomationTagFilter() {
        return GitHubDeleteRepoAutomationTagFilterBuilder.builder()
                .expectedTagVersion("expected_tag_version")
                .build();
    }

    public static GitHubDetachAutomationTagFilter detachAutomationTagFilter() {
        return GitHubDetachAutomationTagFilterBuilder.builder()
                .expectedTagMembershipVersion("expected_tag_membership_version")
                .build();
    }

    public static GitHubEditRepoAutomationPayload editRepoAutomationPayload() {
        return GitHubEditRepoAutomationPayloadBuilder.builder()
                .name("name")
                .enabled(true)
                .requireActorWritePermission(true)
                .continuousHistory(true)
                .model("model")
                .reasoningEffort(GitHubAutomationReasoningEffort.EMPTY)
                .triggers(automationTriggerPayload())
                .prompt("prompt")
                .tools(List.of("tool"))
                .build();
    }

    public static GitHubEditRepoAutomationResponse editRepoAutomationResponse() {
        return GitHubEditRepoAutomationResponseBuilder.builder()
                .id("id")
                .tagIds(List.of("tag_id"))
                .unavailableTagIds(List.of("unavailable_tag_id"))
                .tagMembershipVersion("tag_membership_version")
                .name("name")
                .enabled(true)
                .type(GitHubAutomationType.PERSONAL)
                .requireActorWritePermission(true)
                .continuousHistory(true)
                .triggers(automationTriggers())
                .prompt("prompt")
                .tools(List.of("tool"))
                .model("model")
                .reasoningEffort("reasoning_effort")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(editRepoAutomationResponseCreatedBy())
                .build();
    }

    public static GitHubEditRepoAutomationResponseCreatedBy editRepoAutomationResponseCreatedBy() {
        return GitHubEditRepoAutomationResponseCreatedByBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetAutomationRevisionResponse getAutomationRevisionResponse() {
        return GitHubGetAutomationRevisionResponseBuilder.builder()
                .id("id")
                .automationId("automation_id")
                .revisionNumber(3_000_000_000L)
                .changeType(GitHubAutomationRevisionChangeType.CREATED)
                .creator(getAutomationRevisionResponseCreator())
                .editor(getAutomationRevisionResponseEditor())
                .editorType(GitHubAutomationRevisionEditorType.USER)
                .changedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .restoredFromRevisionId("restored_from_revision_id")
                .snapshot(getAutomationRevisionResponseSnapshot())
                .build();
    }

    public static GitHubGetAutomationRevisionResponseCreator getAutomationRevisionResponseCreator() {
        return GitHubGetAutomationRevisionResponseCreatorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetAutomationRevisionResponseEditor getAutomationRevisionResponseEditor() {
        return GitHubGetAutomationRevisionResponseEditorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetAutomationRevisionResponseSnapshot getAutomationRevisionResponseSnapshot() {
        return GitHubGetAutomationRevisionResponseSnapshotBuilder.builder()
                .id("id")
                .name("name")
                .enabled(true)
                .type(GitHubAutomationType.PERSONAL)
                .requireActorWritePermission(true)
                .triggers(automationTriggers())
                .prompt("prompt")
                .tools(List.of("tool"))
                .model("model")
                .reasoningEffort("reasoning_effort")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(getAutomationRevisionResponseSnapshotCreatedBy())
                .build();
    }

    public static GitHubGetAutomationRevisionResponseSnapshotCreatedBy
            getAutomationRevisionResponseSnapshotCreatedBy() {
        return GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetRepoAutomationFilter getRepoAutomationFilter() {
        return GitHubGetRepoAutomationFilterBuilder.builder()
                .isTagMembershipIncluded(true)
                .build();
    }

    public static GitHubGetRepoAutomationResponse getRepoAutomationResponse() {
        return GitHubGetRepoAutomationResponseBuilder.builder()
                .id("id")
                .tagIds(List.of("tag_id"))
                .unavailableTagIds(List.of("unavailable_tag_id"))
                .tagMembershipVersion("tag_membership_version")
                .name("name")
                .enabled(true)
                .type(GitHubAutomationType.PERSONAL)
                .requireActorWritePermission(true)
                .continuousHistory(true)
                .triggers(automationTriggers())
                .prompt("prompt")
                .tools(List.of("tool"))
                .model("model")
                .reasoningEffort("reasoning_effort")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(getRepoAutomationResponseCreatedBy())
                .build();
    }

    public static GitHubGetRepoAutomationResponseCreatedBy getRepoAutomationResponseCreatedBy() {
        return GitHubGetRepoAutomationResponseCreatedByBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListAutomationRevisionsResponse listAutomationRevisionsResponse() {
        return GitHubListAutomationRevisionsResponseBuilder.builder()
                .revisions(List.of(listAutomationRevisionsRevision()))
                .build();
    }

    public static GitHubListAutomationRevisionsRevision listAutomationRevisionsRevision() {
        return GitHubListAutomationRevisionsRevisionBuilder.builder()
                .id("id")
                .automationId("automation_id")
                .revisionNumber(3_000_000_000L)
                .changeType(GitHubAutomationRevisionChangeType.CREATED)
                .creator(listAutomationRevisionsRevisionCreator())
                .editor(listAutomationRevisionsRevisionEditor())
                .editorType(GitHubAutomationRevisionEditorType.USER)
                .changedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .restoredFromRevisionId("restored_from_revision_id")
                .snapshot(listAutomationRevisionsRevisionSnapshot())
                .build();
    }

    public static GitHubListAutomationRevisionsRevisionCreator listAutomationRevisionsRevisionCreator() {
        return GitHubListAutomationRevisionsRevisionCreatorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListAutomationRevisionsRevisionEditor listAutomationRevisionsRevisionEditor() {
        return GitHubListAutomationRevisionsRevisionEditorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListAutomationRevisionsRevisionSnapshot listAutomationRevisionsRevisionSnapshot() {
        return GitHubListAutomationRevisionsRevisionSnapshotBuilder.builder()
                .id("id")
                .name("name")
                .enabled(true)
                .type(GitHubAutomationType.PERSONAL)
                .requireActorWritePermission(true)
                .triggers(automationTriggers())
                .prompt("prompt")
                .tools(List.of("tool"))
                .model("model")
                .reasoningEffort("reasoning_effort")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(listAutomationRevisionsRevisionSnapshotCreatedBy())
                .build();
    }

    public static GitHubListAutomationRevisionsRevisionSnapshotCreatedBy
            listAutomationRevisionsRevisionSnapshotCreatedBy() {
        return GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListAutomationsFilter listAutomationsFilter() {
        return GitHubListAutomationsFilterBuilder.builder()
                .type(GitHubAutomationListType.PERSONAL)
                .build();
    }

    public static GitHubListAutomationsItem listAutomationsItem() {
        return GitHubListAutomationsItemBuilder.builder()
                .tools(List.of("tool"))
                .id("id")
                .repository(listAutomationsItemRepository())
                .name("name")
                .enabled(true)
                .type(GitHubAutomationType.PERSONAL)
                .requireActorWritePermission(true)
                .model("model")
                .reasoningEffort("reasoning_effort")
                .triggers(automationTriggers())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(listAutomationsItemCreatedBy())
                .build();
    }

    public static GitHubListAutomationsItemCreatedBy listAutomationsItemCreatedBy() {
        return GitHubListAutomationsItemCreatedByBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListAutomationsItemRepository listAutomationsItemRepository() {
        return GitHubListAutomationsItemRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .owner("owner")
                .name("name")
                .build();
    }

    public static GitHubListAvailableRepoAutomationToolsResponse listAvailableRepoAutomationToolsResponse() {
        return GitHubListAvailableRepoAutomationToolsResponseBuilder.builder()
                .toolGroups(List.of(listAvailableRepoAutomationToolsResponseToolGroup()))
                .mcpServers(List.of(listAvailableRepoAutomationToolsResponseMcpServer()))
                .build();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseMcpServer
            listAvailableRepoAutomationToolsResponseMcpServer() {
        return GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder.builder()
                .name("name")
                .tools(List.of(listAvailableRepoAutomationToolsResponseMcpServerTool()))
                .supportsWildcard(true)
                .build();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseMcpServerTool
            listAvailableRepoAutomationToolsResponseMcpServerTool() {
        return GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder.builder()
                .id("id")
                .build();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseToolGroup
            listAvailableRepoAutomationToolsResponseToolGroup() {
        return GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder.builder()
                .id("id")
                .title("title")
                .tools(List.of(listAvailableRepoAutomationToolsResponseToolGroupTool()))
                .build();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseToolGroupTool
            listAvailableRepoAutomationToolsResponseToolGroupTool() {
        return GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder.builder()
                .id("id")
                .title("title")
                .description("description")
                .scope(GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScope.READ)
                .build();
    }

    public static GitHubListAvailableRepoAutomationTriggersItem listAvailableRepoAutomationTriggersItem() {
        return GitHubListAvailableRepoAutomationTriggersItemBuilder.builder()
                .id("id")
                .title("title")
                .description("description")
                .fields(List.of(listAvailableRepoAutomationTriggersItemField()))
                .build();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemField listAvailableRepoAutomationTriggersItemField() {
        return GitHubListAvailableRepoAutomationTriggersItemFieldBuilder.builder()
                .id("id")
                .label("label")
                .required(true)
                .description("description")
                .schema(listAvailableRepoAutomationTriggersItemFieldSchemaString())
                .build();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray
            listAvailableRepoAutomationTriggersItemFieldSchemaArray() {
        return GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder()
                .type(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType.ARRAY)
                .items(listAvailableRepoAutomationTriggersItemFieldSchemaArrayItems())
                .minItems(1)
                .maxItems(1)
                .uniqueItems(true)
                .build();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems
            listAvailableRepoAutomationTriggersItemFieldSchemaArrayItems() {
        return GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder.builder()
                .type(GitHubAutomationTriggerFieldSchemaArrayItemsType.STRING)
                .enumValues(List.of("enum"))
                .minLength(1)
                .build();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger
            listAvailableRepoAutomationTriggersItemFieldSchemaInteger() {
        return GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder.builder()
                .type(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerType.INTEGER)
                .enumValues(List.of(1))
                .minimum(1)
                .maximum(1)
                .build();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString
            listAvailableRepoAutomationTriggersItemFieldSchemaString() {
        return GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder.builder()
                .type(GitHubAutomationTriggerFieldSchemaArrayItemsType.STRING)
                .enumValues(List.of("enum"))
                .minLength(1)
                .build();
    }

    public static GitHubListRepoAutomationTagsResponse listRepoAutomationTagsResponse() {
        return GitHubListRepoAutomationTagsResponseBuilder.builder()
                .tags(List.of(automationTag()))
                .totalCount(1)
                .build();
    }

    public static GitHubListRepoAutomationTasksFilter listRepoAutomationTasksFilter() {
        return GitHubListRepoAutomationTasksFilterBuilder.builder()
                .sort(GitHubListRepoAutomationTasksSort.UPDATED_AT)
                .direction(GitHubListRepoAutomationTasksDirection.ASC)
                .state("state")
                .isArchived(true)
                .build();
    }

    public static GitHubListRepoAutomationTasksResponse listRepoAutomationTasksResponse() {
        return GitHubListRepoAutomationTasksResponseBuilder.builder()
                .tasks(List.of(listRepoAutomationTasksTask()))
                .build();
    }

    public static GitHubListRepoAutomationTasksTask listRepoAutomationTasksTask() {
        return GitHubListRepoAutomationTasksTaskBuilder.builder()
                .id("id")
                .url("url")
                .htmlUrl("html_url")
                .name("name")
                .clients(List.of(listRepoAutomationTasksTaskClient()))
                .creator(listRepoAutomationTasksTaskCreator())
                .creatorType(GitHubListRepoAutomationTasksTaskCreatorType.USER)
                .userCollaborators(List.of(listRepoAutomationTasksTaskUserCollaborator()))
                .owner(listRepoAutomationTasksTaskOwner())
                .repository(listRepoAutomationTasksTaskRepository())
                .state(GitHubListRepoAutomationTasksTaskState.QUEUED)
                .sessionCount(1)
                .artifacts(List.of(listRepoAutomationTasksTaskArtifact()))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .customAgent(listRepoAutomationTasksTaskCustomAgent())
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskArtifact listRepoAutomationTasksTaskArtifact() {
        return GitHubListRepoAutomationTasksTaskArtifactBuilder.builder()
                .provider(GitHubListRepoAutomationTasksTaskArtifactProvider.GITHUB)
                .type(GitHubListRepoAutomationTasksTaskArtifactType.PULL)
                .data(listRepoAutomationTasksTaskArtifactDataById())
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskArtifactDataById listRepoAutomationTasksTaskArtifactDataById() {
        return GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder.builder()
                .id(3_000_000_000L)
                .globalId("global_id")
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskArtifactDataByRef listRepoAutomationTasksTaskArtifactDataByRef() {
        return GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder.builder()
                .headRef("head_ref")
                .baseRef("base_ref")
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskClient listRepoAutomationTasksTaskClient() {
        return GitHubListRepoAutomationTasksTaskClientBuilder.builder()
                .integrationId("github-mobile-ios")
                .slug("copilot-mobile-ios")
                .creator(true)
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskCreator listRepoAutomationTasksTaskCreator() {
        return GitHubListRepoAutomationTasksTaskCreatorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskCustomAgent listRepoAutomationTasksTaskCustomAgent() {
        return GitHubListRepoAutomationTasksTaskCustomAgentBuilder.builder()
                .id("id")
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskOwner listRepoAutomationTasksTaskOwner() {
        return GitHubListRepoAutomationTasksTaskOwnerBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskRepository listRepoAutomationTasksTaskRepository() {
        return GitHubListRepoAutomationTasksTaskRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListRepoAutomationTasksTaskUserCollaborator listRepoAutomationTasksTaskUserCollaborator() {
        return GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListRepoAutomationsAutomation listRepoAutomationsAutomation() {
        return GitHubListRepoAutomationsAutomationBuilder.builder()
                .tools(List.of("tool"))
                .id("id")
                .tagIds(List.of("tag_id"))
                .unavailableTagIds(List.of("unavailable_tag_id"))
                .tagMembershipVersion("tag_membership_version")
                .name("name")
                .enabled(true)
                .type(GitHubAutomationType.PERSONAL)
                .requireActorWritePermission(true)
                .model("model")
                .reasoningEffort("reasoning_effort")
                .triggers(automationTriggers())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(listRepoAutomationsAutomationCreatedBy())
                .build();
    }

    public static GitHubListRepoAutomationsAutomationCreatedBy listRepoAutomationsAutomationCreatedBy() {
        return GitHubListRepoAutomationsAutomationCreatedByBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListRepoAutomationsFilter listRepoAutomationsFilter() {
        return GitHubListRepoAutomationsFilterBuilder.builder()
                .type(GitHubAutomationListType.PERSONAL)
                .tagId("tag_id")
                .isTagMembershipIncluded(true)
                .build();
    }

    public static GitHubListRepoAutomationsResponse listRepoAutomationsResponse() {
        return GitHubListRepoAutomationsResponseBuilder.builder()
                .automations(List.of(listRepoAutomationsAutomation()))
                .totalCount(1)
                .build();
    }

    public static GitHubUpdateRepoAutomationTagPayload updateRepoAutomationTagPayload() {
        return GitHubUpdateRepoAutomationTagPayloadBuilder.builder()
                .name("name")
                .description("description")
                .expectedTagVersion("expected_tag_version")
                .build();
    }
}
