package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AgentAutomationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAttachAutomationTagPayloadIsCopied() {
        final GitHubAttachAutomationTagPayload fixture = AgentAutomationsCatalogFixtures.attachAutomationTagPayload();

        assertThat(GitHubAttachAutomationTagPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationAlertTriggerIsCopied() {
        final GitHubAutomationAlertTrigger fixture = AgentAutomationsCatalogFixtures.automationAlertTrigger();

        assertThat(GitHubAutomationAlertTriggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationAlertTriggerPayloadIsCopied() {
        final GitHubAutomationAlertTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationAlertTriggerPayload();

        assertThat(GitHubAutomationAlertTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationCompletedTriggerIsCopied() {
        final GitHubAutomationCompletedTrigger fixture = AgentAutomationsCatalogFixtures.automationCompletedTrigger();

        assertThat(GitHubAutomationCompletedTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationCompletedTriggerPayloadIsCopied() {
        final GitHubAutomationCompletedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationCompletedTriggerPayload();

        assertThat(GitHubAutomationCompletedTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationConfigurationIsCopied() {
        final GitHubAutomationConfiguration fixture = AgentAutomationsCatalogFixtures.automationConfiguration();

        assertThat(GitHubAutomationConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationDiscussionCommentTriggerIsCopied() {
        final GitHubAutomationDiscussionCommentTrigger fixture =
                AgentAutomationsCatalogFixtures.automationDiscussionCommentTrigger();

        assertThat(GitHubAutomationDiscussionCommentTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationDiscussionCommentTriggerPayloadIsCopied() {
        final GitHubAutomationDiscussionCommentTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload();

        assertThat(GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationDiscussionTriggerIsCopied() {
        final GitHubAutomationDiscussionTrigger fixture = AgentAutomationsCatalogFixtures.automationDiscussionTrigger();

        assertThat(GitHubAutomationDiscussionTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationDiscussionTriggerPayloadIsCopied() {
        final GitHubAutomationDiscussionTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationDiscussionTriggerPayload();

        assertThat(GitHubAutomationDiscussionTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationFailedTriggerIsCopied() {
        final GitHubAutomationFailedTrigger fixture = AgentAutomationsCatalogFixtures.automationFailedTrigger();

        assertThat(GitHubAutomationFailedTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationFailedTriggerPayloadIsCopied() {
        final GitHubAutomationFailedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationFailedTriggerPayload();

        assertThat(GitHubAutomationFailedTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIntervalTriggerIsCopied() {
        final GitHubAutomationIntervalTrigger fixture = AgentAutomationsCatalogFixtures.automationIntervalTrigger();

        assertThat(GitHubAutomationIntervalTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIntervalTriggerPayloadIsCopied() {
        final GitHubAutomationIntervalTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload();

        assertThat(GitHubAutomationIntervalTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIssueAssignedTriggerIsCopied() {
        final GitHubAutomationIssueAssignedTrigger fixture =
                AgentAutomationsCatalogFixtures.automationIssueAssignedTrigger();

        assertThat(GitHubAutomationIssueAssignedTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIssueAssignedTriggerPayloadIsCopied() {
        final GitHubAutomationIssueAssignedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIssueAssignedTriggerPayload();

        assertThat(GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIssueCommentTriggerIsCopied() {
        final GitHubAutomationIssueCommentTrigger fixture =
                AgentAutomationsCatalogFixtures.automationIssueCommentTrigger();

        assertThat(GitHubAutomationIssueCommentTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIssueCommentTriggerPayloadIsCopied() {
        final GitHubAutomationIssueCommentTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIssueCommentTriggerPayload();

        assertThat(GitHubAutomationIssueCommentTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIssueLabeledTriggerIsCopied() {
        final GitHubAutomationIssueLabeledTrigger fixture =
                AgentAutomationsCatalogFixtures.automationIssueLabeledTrigger();

        assertThat(GitHubAutomationIssueLabeledTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIssueLabeledTriggerPayloadIsCopied() {
        final GitHubAutomationIssueLabeledTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIssueLabeledTriggerPayload();

        assertThat(GitHubAutomationIssueLabeledTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIssueTriggerIsCopied() {
        final GitHubAutomationIssueTrigger fixture = AgentAutomationsCatalogFixtures.automationIssueTrigger();

        assertThat(GitHubAutomationIssueTriggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationIssueTriggerPayloadIsCopied() {
        final GitHubAutomationIssueTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIssueTriggerPayload();

        assertThat(GitHubAutomationIssueTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestAssignedTriggerIsCopied() {
        final GitHubAutomationPullRequestAssignedTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger();

        assertThat(GitHubAutomationPullRequestAssignedTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestAssignedTriggerPayloadIsCopied() {
        final GitHubAutomationPullRequestAssignedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload();

        assertThat(GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestCommentTriggerIsCopied() {
        final GitHubAutomationPullRequestCommentTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger();

        assertThat(GitHubAutomationPullRequestCommentTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestCommentTriggerPayloadIsCopied() {
        final GitHubAutomationPullRequestCommentTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload();

        assertThat(GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestLabeledTriggerIsCopied() {
        final GitHubAutomationPullRequestLabeledTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger();

        assertThat(GitHubAutomationPullRequestLabeledTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestLabeledTriggerPayloadIsCopied() {
        final GitHubAutomationPullRequestLabeledTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload();

        assertThat(GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestReviewSubmittedTriggerIsCopied() {
        final GitHubAutomationPullRequestReviewSubmittedTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger();

        assertThat(GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestReviewSubmittedTriggerPayloadIsCopied() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload();

        assertThat(GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestTriggerIsCopied() {
        final GitHubAutomationPullRequestTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestTrigger();

        assertThat(GitHubAutomationPullRequestTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationPullRequestTriggerPayloadIsCopied() {
        final GitHubAutomationPullRequestTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload();

        assertThat(GitHubAutomationPullRequestTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationTagIsCopied() {
        final GitHubAutomationTag fixture = AgentAutomationsCatalogFixtures.automationTag();

        assertThat(GitHubAutomationTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationTagMembershipIsCopied() {
        final GitHubAutomationTagMembership fixture = AgentAutomationsCatalogFixtures.automationTagMembership();

        assertThat(GitHubAutomationTagMembershipBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationTriggerPayloadIsCopied() {
        final GitHubAutomationTriggerPayload fixture = AgentAutomationsCatalogFixtures.automationTriggerPayload();

        assertThat(GitHubAutomationTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationTriggersIsCopied() {
        final GitHubAutomationTriggers fixture = AgentAutomationsCatalogFixtures.automationTriggers();

        assertThat(GitHubAutomationTriggersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationWorkflowRunTriggerIsCopied() {
        final GitHubAutomationWorkflowRunTrigger fixture =
                AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger();

        assertThat(GitHubAutomationWorkflowRunTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomationWorkflowRunTriggerPayloadIsCopied() {
        final GitHubAutomationWorkflowRunTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload();

        assertThat(GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoAutomationPayloadIsCopied() {
        final GitHubCreateRepoAutomationPayload fixture = AgentAutomationsCatalogFixtures.createRepoAutomationPayload();

        assertThat(GitHubCreateRepoAutomationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoAutomationResponseIsCopied() {
        final GitHubCreateRepoAutomationResponse fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationResponse();

        assertThat(GitHubCreateRepoAutomationResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoAutomationResponseCreatedByIsCopied() {
        final GitHubCreateRepoAutomationResponseCreatedBy fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationResponseCreatedBy();

        assertThat(GitHubCreateRepoAutomationResponseCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoAutomationTagPayloadIsCopied() {
        final GitHubCreateRepoAutomationTagPayload fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationTagPayload();

        assertThat(GitHubCreateRepoAutomationTagPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoAutomationTaskPayloadIsCopied() {
        final GitHubCreateRepoAutomationTaskPayload fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload();

        assertThat(GitHubCreateRepoAutomationTaskPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoAutomationTaskResponseIsCopied() {
        final GitHubCreateRepoAutomationTaskResponse fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationTaskResponse();

        assertThat(GitHubCreateRepoAutomationTaskResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteRepoAutomationTagFilterIsCopied() {
        final GitHubDeleteRepoAutomationTagFilter fixture =
                AgentAutomationsCatalogFixtures.deleteRepoAutomationTagFilter();

        assertThat(GitHubDeleteRepoAutomationTagFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDetachAutomationTagFilterIsCopied() {
        final GitHubDetachAutomationTagFilter fixture = AgentAutomationsCatalogFixtures.detachAutomationTagFilter();

        assertThat(GitHubDetachAutomationTagFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEditRepoAutomationPayloadIsCopied() {
        final GitHubEditRepoAutomationPayload fixture = AgentAutomationsCatalogFixtures.editRepoAutomationPayload();

        assertThat(GitHubEditRepoAutomationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEditRepoAutomationResponseIsCopied() {
        final GitHubEditRepoAutomationResponse fixture = AgentAutomationsCatalogFixtures.editRepoAutomationResponse();

        assertThat(GitHubEditRepoAutomationResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEditRepoAutomationResponseCreatedByIsCopied() {
        final GitHubEditRepoAutomationResponseCreatedBy fixture =
                AgentAutomationsCatalogFixtures.editRepoAutomationResponseCreatedBy();

        assertThat(GitHubEditRepoAutomationResponseCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAutomationRevisionResponseIsCopied() {
        final GitHubGetAutomationRevisionResponse fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponse();

        assertThat(GitHubGetAutomationRevisionResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAutomationRevisionResponseCreatorIsCopied() {
        final GitHubGetAutomationRevisionResponseCreator fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponseCreator();

        assertThat(GitHubGetAutomationRevisionResponseCreatorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAutomationRevisionResponseEditorIsCopied() {
        final GitHubGetAutomationRevisionResponseEditor fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponseEditor();

        assertThat(GitHubGetAutomationRevisionResponseEditorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAutomationRevisionResponseSnapshotIsCopied() {
        final GitHubGetAutomationRevisionResponseSnapshot fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponseSnapshot();

        assertThat(GitHubGetAutomationRevisionResponseSnapshotBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAutomationRevisionResponseSnapshotCreatedByIsCopied() {
        final GitHubGetAutomationRevisionResponseSnapshotCreatedBy fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponseSnapshotCreatedBy();

        assertThat(GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoAutomationFilterIsCopied() {
        final GitHubGetRepoAutomationFilter fixture = AgentAutomationsCatalogFixtures.getRepoAutomationFilter();

        assertThat(GitHubGetRepoAutomationFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoAutomationResponseIsCopied() {
        final GitHubGetRepoAutomationResponse fixture = AgentAutomationsCatalogFixtures.getRepoAutomationResponse();

        assertThat(GitHubGetRepoAutomationResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoAutomationResponseCreatedByIsCopied() {
        final GitHubGetRepoAutomationResponseCreatedBy fixture =
                AgentAutomationsCatalogFixtures.getRepoAutomationResponseCreatedBy();

        assertThat(GitHubGetRepoAutomationResponseCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationRevisionsResponseIsCopied() {
        final GitHubListAutomationRevisionsResponse fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsResponse();

        assertThat(GitHubListAutomationRevisionsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationRevisionsRevisionIsCopied() {
        final GitHubListAutomationRevisionsRevision fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevision();

        assertThat(GitHubListAutomationRevisionsRevisionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationRevisionsRevisionCreatorIsCopied() {
        final GitHubListAutomationRevisionsRevisionCreator fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevisionCreator();

        assertThat(GitHubListAutomationRevisionsRevisionCreatorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationRevisionsRevisionEditorIsCopied() {
        final GitHubListAutomationRevisionsRevisionEditor fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevisionEditor();

        assertThat(GitHubListAutomationRevisionsRevisionEditorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationRevisionsRevisionSnapshotIsCopied() {
        final GitHubListAutomationRevisionsRevisionSnapshot fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevisionSnapshot();

        assertThat(GitHubListAutomationRevisionsRevisionSnapshotBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationRevisionsRevisionSnapshotCreatedByIsCopied() {
        final GitHubListAutomationRevisionsRevisionSnapshotCreatedBy fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevisionSnapshotCreatedBy();

        assertThat(GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationsFilterIsCopied() {
        final GitHubListAutomationsFilter fixture = AgentAutomationsCatalogFixtures.listAutomationsFilter();

        assertThat(GitHubListAutomationsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationsItemIsCopied() {
        final GitHubListAutomationsItem fixture = AgentAutomationsCatalogFixtures.listAutomationsItem();

        assertThat(GitHubListAutomationsItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationsItemCreatedByIsCopied() {
        final GitHubListAutomationsItemCreatedBy fixture =
                AgentAutomationsCatalogFixtures.listAutomationsItemCreatedBy();

        assertThat(GitHubListAutomationsItemCreatedByBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAutomationsItemRepositoryIsCopied() {
        final GitHubListAutomationsItemRepository fixture =
                AgentAutomationsCatalogFixtures.listAutomationsItemRepository();

        assertThat(GitHubListAutomationsItemRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationToolsResponseIsCopied() {
        final GitHubListAvailableRepoAutomationToolsResponse fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponse();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationToolsResponseMcpServerIsCopied() {
        final GitHubListAvailableRepoAutomationToolsResponseMcpServer fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponseMcpServer();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationToolsResponseMcpServerToolIsCopied() {
        final GitHubListAvailableRepoAutomationToolsResponseMcpServerTool fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponseMcpServerTool();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationToolsResponseToolGroupIsCopied() {
        final GitHubListAvailableRepoAutomationToolsResponseToolGroup fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponseToolGroup();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationToolsResponseToolGroupToolIsCopied() {
        final GitHubListAvailableRepoAutomationToolsResponseToolGroupTool fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponseToolGroupTool();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationTriggersItemIsCopied() {
        final GitHubListAvailableRepoAutomationTriggersItem fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItem();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationTriggersItemFieldIsCopied() {
        final GitHubListAvailableRepoAutomationTriggersItemField fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemField();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationTriggersItemFieldSchemaArrayIsCopied() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemFieldSchemaArray();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsIsCopied() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemFieldSchemaArrayItems();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationTriggersItemFieldSchemaIntegerIsCopied() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemFieldSchemaInteger();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAvailableRepoAutomationTriggersItemFieldSchemaStringIsCopied() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemFieldSchemaString();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTagsResponseIsCopied() {
        final GitHubListRepoAutomationTagsResponse fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTagsResponse();

        assertThat(GitHubListRepoAutomationTagsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksFilterIsCopied() {
        final GitHubListRepoAutomationTasksFilter fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksFilter();

        assertThat(GitHubListRepoAutomationTasksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksResponseIsCopied() {
        final GitHubListRepoAutomationTasksResponse fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksResponse();

        assertThat(GitHubListRepoAutomationTasksResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskIsCopied() {
        final GitHubListRepoAutomationTasksTask fixture = AgentAutomationsCatalogFixtures.listRepoAutomationTasksTask();

        assertThat(GitHubListRepoAutomationTasksTaskBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskArtifactIsCopied() {
        final GitHubListRepoAutomationTasksTaskArtifact fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskArtifact();

        assertThat(GitHubListRepoAutomationTasksTaskArtifactBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskArtifactDataByIdIsCopied() {
        final GitHubListRepoAutomationTasksTaskArtifactDataById fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskArtifactDataById();

        assertThat(GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskArtifactDataByRefIsCopied() {
        final GitHubListRepoAutomationTasksTaskArtifactDataByRef fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskArtifactDataByRef();

        assertThat(GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskClientIsCopied() {
        final GitHubListRepoAutomationTasksTaskClient fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskClient();

        assertThat(GitHubListRepoAutomationTasksTaskClientBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskCreatorIsCopied() {
        final GitHubListRepoAutomationTasksTaskCreator fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskCreator();

        assertThat(GitHubListRepoAutomationTasksTaskCreatorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskCustomAgentIsCopied() {
        final GitHubListRepoAutomationTasksTaskCustomAgent fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskCustomAgent();

        assertThat(GitHubListRepoAutomationTasksTaskCustomAgentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskOwnerIsCopied() {
        final GitHubListRepoAutomationTasksTaskOwner fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskOwner();

        assertThat(GitHubListRepoAutomationTasksTaskOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskRepositoryIsCopied() {
        final GitHubListRepoAutomationTasksTaskRepository fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskRepository();

        assertThat(GitHubListRepoAutomationTasksTaskRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationTasksTaskUserCollaboratorIsCopied() {
        final GitHubListRepoAutomationTasksTaskUserCollaborator fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskUserCollaborator();

        assertThat(GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationsAutomationIsCopied() {
        final GitHubListRepoAutomationsAutomation fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationsAutomation();

        assertThat(GitHubListRepoAutomationsAutomationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationsAutomationCreatedByIsCopied() {
        final GitHubListRepoAutomationsAutomationCreatedBy fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationsAutomationCreatedBy();

        assertThat(GitHubListRepoAutomationsAutomationCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationsFilterIsCopied() {
        final GitHubListRepoAutomationsFilter fixture = AgentAutomationsCatalogFixtures.listRepoAutomationsFilter();

        assertThat(GitHubListRepoAutomationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoAutomationsResponseIsCopied() {
        final GitHubListRepoAutomationsResponse fixture = AgentAutomationsCatalogFixtures.listRepoAutomationsResponse();

        assertThat(GitHubListRepoAutomationsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepoAutomationTagPayloadIsCopied() {
        final GitHubUpdateRepoAutomationTagPayload fixture =
                AgentAutomationsCatalogFixtures.updateRepoAutomationTagPayload();

        assertThat(GitHubUpdateRepoAutomationTagPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
