package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssuesCatalogFixturesTest {

    @Test
    void addAssigneesAssigneeDetails_shouldEqualItsBuilderCopy() {
        final GitHubAddAssigneesAssigneeDetails fixture = IssuesCatalogFixtures.addAssigneesAssigneeDetails();

        assertThat(GitHubAddAssigneesAssigneeDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addAssigneesPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddAssigneesPayload fixture = IssuesCatalogFixtures.addAssigneesPayload();

        assertThat(GitHubAddAssigneesPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addBlockedByDependencyPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddBlockedByDependencyPayload fixture = IssuesCatalogFixtures.addBlockedByDependencyPayload();

        assertThat(GitHubAddBlockedByDependencyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addIssueFieldValuesPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddIssueFieldValuesPayload fixture = IssuesCatalogFixtures.addIssueFieldValuesPayload();

        assertThat(GitHubAddIssueFieldValuesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addLabelsLabelDetails_shouldEqualItsBuilderCopy() {
        final GitHubAddLabelsLabelDetails fixture = IssuesCatalogFixtures.addLabelsLabelDetails();

        assertThat(GitHubAddLabelsLabelDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addLabelsPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddLabelsPayload fixture = IssuesCatalogFixtures.addLabelsPayload();

        assertThat(GitHubAddLabelsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addRelatesToPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddRelatesToPayload fixture = IssuesCatalogFixtures.addRelatesToPayload();

        assertThat(GitHubAddRelatesToPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addSubIssuePayload_shouldEqualItsBuilderCopy() {
        final GitHubAddSubIssuePayload fixture = IssuesCatalogFixtures.addSubIssuePayload();

        assertThat(GitHubAddSubIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCommentPayload fixture = IssuesCatalogFixtures.createCommentPayload();

        assertThat(GitHubCreateCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createIssueArtifactPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateIssueArtifactPayload fixture = IssuesCatalogFixtures.createIssueArtifactPayload();

        assertThat(GitHubCreateIssueArtifactPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createIssueFieldValue_shouldEqualItsBuilderCopy() {
        final GitHubCreateIssueFieldValue fixture = IssuesCatalogFixtures.createIssueFieldValue();

        assertThat(GitHubCreateIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createIssueLabelDetails_shouldEqualItsBuilderCopy() {
        final GitHubCreateIssueLabelDetails fixture = IssuesCatalogFixtures.createIssueLabelDetails();

        assertThat(GitHubCreateIssueLabelDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createLabelPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateLabelPayload fixture = IssuesCatalogFixtures.createLabelPayload();

        assertThat(GitHubCreateLabelPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createMilestonePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateMilestonePayload fixture = IssuesCatalogFixtures.createMilestonePayload();

        assertThat(GitHubCreateMilestonePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePayload fixture = IssuesCatalogFixtures.createPayload();

        assertThat(GitHubCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getIssueArtifactResponseWithVersions_shouldEqualItsBuilderCopy() {
        final GitHubGetIssueArtifactResponseWithVersions fixture =
                IssuesCatalogFixtures.getIssueArtifactResponseWithVersions();

        assertThat(GitHubGetIssueArtifactResponseWithVersionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getIssueArtifactResponseWithVersionsVersion_shouldEqualItsBuilderCopy() {
        final GitHubGetIssueArtifactResponseWithVersionsVersion fixture =
                IssuesCatalogFixtures.getIssueArtifactResponseWithVersionsVersion();

        assertThat(GitHubGetIssueArtifactResponseWithVersionsVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getIssueArtifactResponseWithVersionsVersionActor_shouldEqualItsBuilderCopy() {
        final GitHubGetIssueArtifactResponseWithVersionsVersionActor fixture =
                IssuesCatalogFixtures.getIssueArtifactResponseWithVersionsVersionActor();

        assertThat(GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void issueArtifact_shouldEqualItsBuilderCopy() {
        final GitHubIssueArtifact fixture = IssuesCatalogFixtures.issueArtifact();

        assertThat(GitHubIssueArtifactBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueArtifactCreator_shouldEqualItsBuilderCopy() {
        final GitHubIssueArtifactCreator fixture = IssuesCatalogFixtures.issueArtifactCreator();

        assertThat(GitHubIssueArtifactCreatorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueArtifactUpdatedByActor_shouldEqualItsBuilderCopy() {
        final GitHubIssueArtifactUpdatedByActor fixture = IssuesCatalogFixtures.issueArtifactUpdatedByActor();

        assertThat(GitHubIssueArtifactUpdatedByActorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueEvent_shouldEqualItsBuilderCopy() {
        final GitHubIssueEvent fixture = IssuesCatalogFixtures.issueEvent();

        assertThat(GitHubIssueEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueEventDismissedReview_shouldEqualItsBuilderCopy() {
        final GitHubIssueEventDismissedReview fixture = IssuesCatalogFixtures.issueEventDismissedReview();

        assertThat(GitHubIssueEventDismissedReviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueEventForIssue_shouldEqualItsBuilderCopy() {
        final GitHubIssueEventForIssue fixture = IssuesCatalogFixtures.issueEventForIssue();

        assertThat(GitHubIssueEventForIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueEventIntent_shouldEqualItsBuilderCopy() {
        final GitHubIssueEventIntent fixture = IssuesCatalogFixtures.issueEventIntent();

        assertThat(GitHubIssueEventIntentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueEventLabel_shouldEqualItsBuilderCopy() {
        final GitHubIssueEventLabel fixture = IssuesCatalogFixtures.issueEventLabel();

        assertThat(GitHubIssueEventLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueEventMilestone_shouldEqualItsBuilderCopy() {
        final GitHubIssueEventMilestone fixture = IssuesCatalogFixtures.issueEventMilestone();

        assertThat(GitHubIssueEventMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueEventProjectCard_shouldEqualItsBuilderCopy() {
        final GitHubIssueEventProjectCard fixture = IssuesCatalogFixtures.issueEventProjectCard();

        assertThat(GitHubIssueEventProjectCardBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueEventRename_shouldEqualItsBuilderCopy() {
        final GitHubIssueEventRename fixture = IssuesCatalogFixtures.issueEventRename();

        assertThat(GitHubIssueEventRenameBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueReference_shouldEqualItsBuilderCopy() {
        final GitHubIssueReference fixture = IssuesCatalogFixtures.issueReference();

        assertThat(GitHubIssueReferenceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueReferenceIssueType_shouldEqualItsBuilderCopy() {
        final GitHubIssueReferenceIssueType fixture = IssuesCatalogFixtures.issueReferenceIssueType();

        assertThat(GitHubIssueReferenceIssueTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueSuggestion_shouldEqualItsBuilderCopy() {
        final GitHubIssueSuggestion fixture = IssuesCatalogFixtures.issueSuggestion();

        assertThat(GitHubIssueSuggestionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueTypeWebhook_shouldEqualItsBuilderCopy() {
        final GitHubIssueTypeWebhook fixture = IssuesCatalogFixtures.issueTypeWebhook();

        assertThat(GitHubIssueTypeWebhookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueUpdate_shouldEqualItsBuilderCopy() {
        final GitHubIssueUpdate fixture = IssuesCatalogFixtures.issueUpdate();

        assertThat(GitHubIssueUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueUpdateAssigneeSuggestion_shouldEqualItsBuilderCopy() {
        final GitHubIssueUpdateAssigneeSuggestion fixture = IssuesCatalogFixtures.issueUpdateAssigneeSuggestion();

        assertThat(GitHubIssueUpdateAssigneeSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueUpdateFieldSuggestion_shouldEqualItsBuilderCopy() {
        final GitHubIssueUpdateFieldSuggestion fixture = IssuesCatalogFixtures.issueUpdateFieldSuggestion();

        assertThat(GitHubIssueUpdateFieldSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueUpdateLabelSuggestion_shouldEqualItsBuilderCopy() {
        final GitHubIssueUpdateLabelSuggestion fixture = IssuesCatalogFixtures.issueUpdateLabelSuggestion();

        assertThat(GitHubIssueUpdateLabelSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueUpdateStateSuggestion_shouldEqualItsBuilderCopy() {
        final GitHubIssueUpdateStateSuggestion fixture = IssuesCatalogFixtures.issueUpdateStateSuggestion();

        assertThat(GitHubIssueUpdateStateSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueUpdateSuggestions_shouldEqualItsBuilderCopy() {
        final GitHubIssueUpdateSuggestions fixture = IssuesCatalogFixtures.issueUpdateSuggestions();

        assertThat(GitHubIssueUpdateSuggestionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueUpdateTypeSuggestion_shouldEqualItsBuilderCopy() {
        final GitHubIssueUpdateTypeSuggestion fixture = IssuesCatalogFixtures.issueUpdateTypeSuggestion();

        assertThat(GitHubIssueUpdateTypeSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listCommentsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListCommentsFilter fixture = IssuesCatalogFixtures.listCommentsFilter();

        assertThat(GitHubListCommentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listCommentsForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListCommentsForRepoFilter fixture = IssuesCatalogFixtures.listCommentsForRepoFilter();

        assertThat(GitHubListCommentsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listEventsForTimelineFilter_shouldEqualItsBuilderCopy() {
        final GitHubListEventsForTimelineFilter fixture = IssuesCatalogFixtures.listEventsForTimelineFilter();

        assertThat(GitHubListEventsForTimelineFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listFilter_shouldEqualItsBuilderCopy() {
        final GitHubListFilter fixture = IssuesCatalogFixtures.listFilter();

        assertThat(GitHubListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForAuthenticatedUserFilter fixture = IssuesCatalogFixtures.listForAuthenticatedUserFilter();

        assertThat(GitHubListForAuthenticatedUserFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForOrgFilter fixture = IssuesCatalogFixtures.listForOrgFilter();

        assertThat(GitHubListForOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForRepoFilter fixture = IssuesCatalogFixtures.listForRepoFilter();

        assertThat(GitHubListForRepoFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listIssueArtifactsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListIssueArtifactsFilter fixture = IssuesCatalogFixtures.listIssueArtifactsFilter();

        assertThat(GitHubListIssueArtifactsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listMilestonesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListMilestonesFilter fixture = IssuesCatalogFixtures.listMilestonesFilter();

        assertThat(GitHubListMilestonesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listSuggestionsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSuggestionsFilter fixture = IssuesCatalogFixtures.listSuggestionsFilter();

        assertThat(GitHubListSuggestionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void lockPayload_shouldEqualItsBuilderCopy() {
        final GitHubLockPayload fixture = IssuesCatalogFixtures.lockPayload();

        assertThat(GitHubLockPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeAssigneesPayload_shouldEqualItsBuilderCopy() {
        final GitHubRemoveAssigneesPayload fixture = IssuesCatalogFixtures.removeAssigneesPayload();

        assertThat(GitHubRemoveAssigneesPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeSubIssuePayload_shouldEqualItsBuilderCopy() {
        final GitHubRemoveSubIssuePayload fixture = IssuesCatalogFixtures.removeSubIssuePayload();

        assertThat(GitHubRemoveSubIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reprioritizeSubIssuePayload_shouldEqualItsBuilderCopy() {
        final GitHubReprioritizeSubIssuePayload fixture = IssuesCatalogFixtures.reprioritizeSubIssuePayload();

        assertThat(GitHubReprioritizeSubIssuePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setIssueFieldValue_shouldEqualItsBuilderCopy() {
        final GitHubSetIssueFieldValue fixture = IssuesCatalogFixtures.setIssueFieldValue();

        assertThat(GitHubSetIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setIssueFieldValuesPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetIssueFieldValuesPayload fixture = IssuesCatalogFixtures.setIssueFieldValuesPayload();

        assertThat(GitHubSetIssueFieldValuesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setLabelsLabelDetails_shouldEqualItsBuilderCopy() {
        final GitHubSetLabelsLabelDetails fixture = IssuesCatalogFixtures.setLabelsLabelDetails();

        assertThat(GitHubSetLabelsLabelDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setLabelsPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetLabelsPayload fixture = IssuesCatalogFixtures.setLabelsPayload();

        assertThat(GitHubSetLabelsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void timelineCommitParent_shouldEqualItsBuilderCopy() {
        final GitHubTimelineCommitParent fixture = IssuesCatalogFixtures.timelineCommitParent();

        assertThat(GitHubTimelineCommitParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void timelineCommitTree_shouldEqualItsBuilderCopy() {
        final GitHubTimelineCommitTree fixture = IssuesCatalogFixtures.timelineCommitTree();

        assertThat(GitHubTimelineCommitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void timelineEvent_shouldEqualItsBuilderCopy() {
        final GitHubTimelineEvent fixture = IssuesCatalogFixtures.timelineEvent();

        assertThat(GitHubTimelineEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void timelineEventLinks_shouldEqualItsBuilderCopy() {
        final GitHubTimelineEventLinks fixture = IssuesCatalogFixtures.timelineEventLinks();

        assertThat(GitHubTimelineEventLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void timelineEventSource_shouldEqualItsBuilderCopy() {
        final GitHubTimelineEventSource fixture = IssuesCatalogFixtures.timelineEventSource();

        assertThat(GitHubTimelineEventSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void timelineGitUser_shouldEqualItsBuilderCopy() {
        final GitHubTimelineGitUser fixture = IssuesCatalogFixtures.timelineGitUser();

        assertThat(GitHubTimelineGitUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void timelineVerification_shouldEqualItsBuilderCopy() {
        final GitHubTimelineVerification fixture = IssuesCatalogFixtures.timelineVerification();

        assertThat(GitHubTimelineVerificationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCommentPayload fixture = IssuesCatalogFixtures.updateCommentPayload();

        assertThat(GitHubUpdateCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIssueArtifactPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateIssueArtifactPayload fixture = IssuesCatalogFixtures.updateIssueArtifactPayload();

        assertThat(GitHubUpdateIssueArtifactPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateIssueAssigneeDetails_shouldEqualItsBuilderCopy() {
        final GitHubUpdateIssueAssigneeDetails fixture = IssuesCatalogFixtures.updateIssueAssigneeDetails();

        assertThat(GitHubUpdateIssueAssigneeDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateIssueFieldValue_shouldEqualItsBuilderCopy() {
        final GitHubUpdateIssueFieldValue fixture = IssuesCatalogFixtures.updateIssueFieldValue();

        assertThat(GitHubUpdateIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIssueLabelDetails_shouldEqualItsBuilderCopy() {
        final GitHubUpdateIssueLabelDetails fixture = IssuesCatalogFixtures.updateIssueLabelDetails();

        assertThat(GitHubUpdateIssueLabelDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateIssueTypeDetails_shouldEqualItsBuilderCopy() {
        final GitHubUpdateIssueTypeDetails fixture = IssuesCatalogFixtures.updateIssueTypeDetails();

        assertThat(GitHubUpdateIssueTypeDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateLabelPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateLabelPayload fixture = IssuesCatalogFixtures.updateLabelPayload();

        assertThat(GitHubUpdateLabelPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateMilestonePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateMilestonePayload fixture = IssuesCatalogFixtures.updateMilestonePayload();

        assertThat(GitHubUpdateMilestonePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePayload fixture = IssuesCatalogFixtures.updatePayload();

        assertThat(GitHubUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
