package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AgentAutomationsCatalogFixturesTest {

    @Test
    void automationAlertTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationAlertTrigger fixture = AgentAutomationsCatalogFixtures.automationAlertTrigger();

        assertThat(GitHubAutomationAlertTriggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void automationAlertTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationAlertTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationAlertTriggerPayload();

        assertThat(GitHubAutomationAlertTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationCompletedTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationCompletedTrigger fixture = AgentAutomationsCatalogFixtures.automationCompletedTrigger();

        assertThat(GitHubAutomationCompletedTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationCompletedTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationCompletedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationCompletedTriggerPayload();

        assertThat(GitHubAutomationCompletedTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationDiscussionCommentTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationDiscussionCommentTrigger fixture =
                AgentAutomationsCatalogFixtures.automationDiscussionCommentTrigger();

        assertThat(GitHubAutomationDiscussionCommentTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationDiscussionCommentTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationDiscussionCommentTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload();

        assertThat(GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationDiscussionTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationDiscussionTrigger fixture = AgentAutomationsCatalogFixtures.automationDiscussionTrigger();

        assertThat(GitHubAutomationDiscussionTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationDiscussionTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationDiscussionTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationDiscussionTriggerPayload();

        assertThat(GitHubAutomationDiscussionTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationFailedTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationFailedTrigger fixture = AgentAutomationsCatalogFixtures.automationFailedTrigger();

        assertThat(GitHubAutomationFailedTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationFailedTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationFailedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationFailedTriggerPayload();

        assertThat(GitHubAutomationFailedTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIntervalTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIntervalTrigger fixture = AgentAutomationsCatalogFixtures.automationIntervalTrigger();

        assertThat(GitHubAutomationIntervalTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIntervalTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIntervalTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload();

        assertThat(GitHubAutomationIntervalTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIssueAssignedTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIssueAssignedTrigger fixture =
                AgentAutomationsCatalogFixtures.automationIssueAssignedTrigger();

        assertThat(GitHubAutomationIssueAssignedTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIssueAssignedTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIssueAssignedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIssueAssignedTriggerPayload();

        assertThat(GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIssueCommentTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIssueCommentTrigger fixture =
                AgentAutomationsCatalogFixtures.automationIssueCommentTrigger();

        assertThat(GitHubAutomationIssueCommentTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIssueCommentTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIssueCommentTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIssueCommentTriggerPayload();

        assertThat(GitHubAutomationIssueCommentTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIssueLabeledTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIssueLabeledTrigger fixture =
                AgentAutomationsCatalogFixtures.automationIssueLabeledTrigger();

        assertThat(GitHubAutomationIssueLabeledTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIssueLabeledTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIssueLabeledTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIssueLabeledTriggerPayload();

        assertThat(GitHubAutomationIssueLabeledTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationIssueTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIssueTrigger fixture = AgentAutomationsCatalogFixtures.automationIssueTrigger();

        assertThat(GitHubAutomationIssueTriggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void automationIssueTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationIssueTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationIssueTriggerPayload();

        assertThat(GitHubAutomationIssueTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestAssignedTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestAssignedTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger();

        assertThat(GitHubAutomationPullRequestAssignedTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestAssignedTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestAssignedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload();

        assertThat(GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestCommentTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestCommentTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger();

        assertThat(GitHubAutomationPullRequestCommentTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestCommentTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestCommentTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload();

        assertThat(GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestLabeledTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestLabeledTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger();

        assertThat(GitHubAutomationPullRequestLabeledTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestLabeledTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestLabeledTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload();

        assertThat(GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestReviewSubmittedTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestReviewSubmittedTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger();

        assertThat(GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestReviewSubmittedTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload();

        assertThat(GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestTrigger fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestTrigger();

        assertThat(GitHubAutomationPullRequestTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationPullRequestTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationPullRequestTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload();

        assertThat(GitHubAutomationPullRequestTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void automationTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationTriggerPayload fixture = AgentAutomationsCatalogFixtures.automationTriggerPayload();

        assertThat(GitHubAutomationTriggerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationTriggers_shouldEqualItsBuilderCopy() {
        final GitHubAutomationTriggers fixture = AgentAutomationsCatalogFixtures.automationTriggers();

        assertThat(GitHubAutomationTriggersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void automationWorkflowRunTrigger_shouldEqualItsBuilderCopy() {
        final GitHubAutomationWorkflowRunTrigger fixture =
                AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger();

        assertThat(GitHubAutomationWorkflowRunTriggerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void automationWorkflowRunTriggerPayload_shouldEqualItsBuilderCopy() {
        final GitHubAutomationWorkflowRunTriggerPayload fixture =
                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload();

        assertThat(GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoAutomationPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoAutomationPayload fixture = AgentAutomationsCatalogFixtures.createRepoAutomationPayload();

        assertThat(GitHubCreateRepoAutomationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoAutomationResponse_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoAutomationResponse fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationResponse();

        assertThat(GitHubCreateRepoAutomationResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoAutomationResponseCreatedBy_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoAutomationResponseCreatedBy fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationResponseCreatedBy();

        assertThat(GitHubCreateRepoAutomationResponseCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoAutomationTaskPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoAutomationTaskPayload fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload();

        assertThat(GitHubCreateRepoAutomationTaskPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoAutomationTaskResponse_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoAutomationTaskResponse fixture =
                AgentAutomationsCatalogFixtures.createRepoAutomationTaskResponse();

        assertThat(GitHubCreateRepoAutomationTaskResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void editRepoAutomationPayload_shouldEqualItsBuilderCopy() {
        final GitHubEditRepoAutomationPayload fixture = AgentAutomationsCatalogFixtures.editRepoAutomationPayload();

        assertThat(GitHubEditRepoAutomationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void editRepoAutomationResponse_shouldEqualItsBuilderCopy() {
        final GitHubEditRepoAutomationResponse fixture = AgentAutomationsCatalogFixtures.editRepoAutomationResponse();

        assertThat(GitHubEditRepoAutomationResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void editRepoAutomationResponseCreatedBy_shouldEqualItsBuilderCopy() {
        final GitHubEditRepoAutomationResponseCreatedBy fixture =
                AgentAutomationsCatalogFixtures.editRepoAutomationResponseCreatedBy();

        assertThat(GitHubEditRepoAutomationResponseCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getAutomationRevisionResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetAutomationRevisionResponse fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponse();

        assertThat(GitHubGetAutomationRevisionResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getAutomationRevisionResponseCreator_shouldEqualItsBuilderCopy() {
        final GitHubGetAutomationRevisionResponseCreator fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponseCreator();

        assertThat(GitHubGetAutomationRevisionResponseCreatorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getAutomationRevisionResponseEditor_shouldEqualItsBuilderCopy() {
        final GitHubGetAutomationRevisionResponseEditor fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponseEditor();

        assertThat(GitHubGetAutomationRevisionResponseEditorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getAutomationRevisionResponseSnapshot_shouldEqualItsBuilderCopy() {
        final GitHubGetAutomationRevisionResponseSnapshot fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponseSnapshot();

        assertThat(GitHubGetAutomationRevisionResponseSnapshotBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getAutomationRevisionResponseSnapshotCreatedBy_shouldEqualItsBuilderCopy() {
        final GitHubGetAutomationRevisionResponseSnapshotCreatedBy fixture =
                AgentAutomationsCatalogFixtures.getAutomationRevisionResponseSnapshotCreatedBy();

        assertThat(GitHubGetAutomationRevisionResponseSnapshotCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getRepoAutomationResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetRepoAutomationResponse fixture = AgentAutomationsCatalogFixtures.getRepoAutomationResponse();

        assertThat(GitHubGetRepoAutomationResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getRepoAutomationResponseCreatedBy_shouldEqualItsBuilderCopy() {
        final GitHubGetRepoAutomationResponseCreatedBy fixture =
                AgentAutomationsCatalogFixtures.getRepoAutomationResponseCreatedBy();

        assertThat(GitHubGetRepoAutomationResponseCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAutomationRevisionsResponse_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationRevisionsResponse fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsResponse();

        assertThat(GitHubListAutomationRevisionsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAutomationRevisionsRevision_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationRevisionsRevision fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevision();

        assertThat(GitHubListAutomationRevisionsRevisionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAutomationRevisionsRevisionCreator_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationRevisionsRevisionCreator fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevisionCreator();

        assertThat(GitHubListAutomationRevisionsRevisionCreatorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAutomationRevisionsRevisionEditor_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationRevisionsRevisionEditor fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevisionEditor();

        assertThat(GitHubListAutomationRevisionsRevisionEditorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAutomationRevisionsRevisionSnapshot_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationRevisionsRevisionSnapshot fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevisionSnapshot();

        assertThat(GitHubListAutomationRevisionsRevisionSnapshotBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAutomationRevisionsRevisionSnapshotCreatedBy_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationRevisionsRevisionSnapshotCreatedBy fixture =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsRevisionSnapshotCreatedBy();

        assertThat(GitHubListAutomationRevisionsRevisionSnapshotCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAutomationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationsFilter fixture = AgentAutomationsCatalogFixtures.listAutomationsFilter();

        assertThat(GitHubListAutomationsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listAutomationsItem_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationsItem fixture = AgentAutomationsCatalogFixtures.listAutomationsItem();

        assertThat(GitHubListAutomationsItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listAutomationsItemCreatedBy_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationsItemCreatedBy fixture =
                AgentAutomationsCatalogFixtures.listAutomationsItemCreatedBy();

        assertThat(GitHubListAutomationsItemCreatedByBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAutomationsItemRepository_shouldEqualItsBuilderCopy() {
        final GitHubListAutomationsItemRepository fixture =
                AgentAutomationsCatalogFixtures.listAutomationsItemRepository();

        assertThat(GitHubListAutomationsItemRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationToolsResponse_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationToolsResponse fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponse();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationToolsResponseMcpServer_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationToolsResponseMcpServer fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponseMcpServer();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationToolsResponseMcpServerTool_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationToolsResponseMcpServerTool fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponseMcpServerTool();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationToolsResponseToolGroup_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationToolsResponseToolGroup fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponseToolGroup();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationToolsResponseToolGroupTool_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationToolsResponseToolGroupTool fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponseToolGroupTool();

        assertThat(GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationTriggersItem_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationTriggersItem fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItem();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationTriggersItemField_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationTriggersItemField fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemField();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationTriggersItemFieldSchemaArray_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemFieldSchemaArray();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationTriggersItemFieldSchemaArrayItems_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemFieldSchemaArrayItems();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationTriggersItemFieldSchemaInteger_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemFieldSchemaInteger();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAvailableRepoAutomationTriggersItemFieldSchemaString_shouldEqualItsBuilderCopy() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString fixture =
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItemFieldSchemaString();

        assertThat(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksFilter fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksFilter();

        assertThat(GitHubListRepoAutomationTasksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksResponse_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksResponse fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksResponse();

        assertThat(GitHubListRepoAutomationTasksResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTask_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTask fixture = AgentAutomationsCatalogFixtures.listRepoAutomationTasksTask();

        assertThat(GitHubListRepoAutomationTasksTaskBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskArtifact_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskArtifact fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskArtifact();

        assertThat(GitHubListRepoAutomationTasksTaskArtifactBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskArtifactDataById_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskArtifactDataById fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskArtifactDataById();

        assertThat(GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskArtifactDataByRef_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskArtifactDataByRef fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskArtifactDataByRef();

        assertThat(GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskClient_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskClient fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskClient();

        assertThat(GitHubListRepoAutomationTasksTaskClientBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskCreator_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskCreator fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskCreator();

        assertThat(GitHubListRepoAutomationTasksTaskCreatorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskCustomAgent_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskCustomAgent fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskCustomAgent();

        assertThat(GitHubListRepoAutomationTasksTaskCustomAgentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskOwner_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskOwner fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskOwner();

        assertThat(GitHubListRepoAutomationTasksTaskOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskRepository_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskRepository fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskRepository();

        assertThat(GitHubListRepoAutomationTasksTaskRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationTasksTaskUserCollaborator_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationTasksTaskUserCollaborator fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskUserCollaborator();

        assertThat(GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationsAutomation_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationsAutomation fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationsAutomation();

        assertThat(GitHubListRepoAutomationsAutomationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationsAutomationCreatedBy_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationsAutomationCreatedBy fixture =
                AgentAutomationsCatalogFixtures.listRepoAutomationsAutomationCreatedBy();

        assertThat(GitHubListRepoAutomationsAutomationCreatedByBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationsFilter fixture = AgentAutomationsCatalogFixtures.listRepoAutomationsFilter();

        assertThat(GitHubListRepoAutomationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoAutomationsResponse_shouldEqualItsBuilderCopy() {
        final GitHubListRepoAutomationsResponse fixture = AgentAutomationsCatalogFixtures.listRepoAutomationsResponse();

        assertThat(GitHubListRepoAutomationsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
