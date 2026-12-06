package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssuesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAddAssigneesAssigneeDetailsIsCopied() {
        final GitHubAddAssigneesAssigneeDetails fixture = IssuesCatalogFixtures.addAssigneesAssigneeDetails();

        assertThat(GitHubAddAssigneesAssigneeDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddAssigneesPayloadIsCopied() {
        final GitHubAddAssigneesPayload fixture = IssuesCatalogFixtures.addAssigneesPayload();

        assertThat(GitHubAddAssigneesPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddBlockedByDependencyPayloadIsCopied() {
        final GitHubAddBlockedByDependencyPayload fixture = IssuesCatalogFixtures.addBlockedByDependencyPayload();

        assertThat(GitHubAddBlockedByDependencyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddIssueFieldValuesPayloadIsCopied() {
        final GitHubAddIssueFieldValuesPayload fixture = IssuesCatalogFixtures.addIssueFieldValuesPayload();

        assertThat(GitHubAddIssueFieldValuesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddLabelsLabelDetailsIsCopied() {
        final GitHubAddLabelsLabelDetails fixture = IssuesCatalogFixtures.addLabelsLabelDetails();

        assertThat(GitHubAddLabelsLabelDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddLabelsPayloadIsCopied() {
        final GitHubAddLabelsPayload fixture = IssuesCatalogFixtures.addLabelsPayload();

        assertThat(GitHubAddLabelsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddRelatesToPayloadIsCopied() {
        final GitHubAddRelatesToPayload fixture = IssuesCatalogFixtures.addRelatesToPayload();

        assertThat(GitHubAddRelatesToPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddSubIssuePayloadIsCopied() {
        final GitHubAddSubIssuePayload fixture = IssuesCatalogFixtures.addSubIssuePayload();

        assertThat(GitHubAddSubIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommentPayloadIsCopied() {
        final GitHubCreateCommentPayload fixture = IssuesCatalogFixtures.createCommentPayload();

        assertThat(GitHubCreateCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueArtifactPayloadIsCopied() {
        final GitHubCreateIssueArtifactPayload fixture = IssuesCatalogFixtures.createIssueArtifactPayload();

        assertThat(GitHubCreateIssueArtifactPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueFieldValueIsCopied() {
        final GitHubCreateIssueFieldValue fixture = IssuesCatalogFixtures.createIssueFieldValue();

        assertThat(GitHubCreateIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueLabelDetailsIsCopied() {
        final GitHubCreateIssueLabelDetails fixture = IssuesCatalogFixtures.createIssueLabelDetails();

        assertThat(GitHubCreateIssueLabelDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssuePayloadIsCopied() {
        final GitHubCreateIssuePayload fixture = IssuesCatalogFixtures.createIssuePayload();

        assertThat(GitHubCreateIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateLabelPayloadIsCopied() {
        final GitHubCreateLabelPayload fixture = IssuesCatalogFixtures.createLabelPayload();

        assertThat(GitHubCreateLabelPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateMilestonePayloadIsCopied() {
        final GitHubCreateMilestonePayload fixture = IssuesCatalogFixtures.createMilestonePayload();

        assertThat(GitHubCreateMilestonePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetIssueArtifactResponseWithVersionsIsCopied() {
        final GitHubGetIssueArtifactResponseWithVersions fixture =
                IssuesCatalogFixtures.getIssueArtifactResponseWithVersions();

        assertThat(GitHubGetIssueArtifactResponseWithVersionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetIssueArtifactResponseWithVersionsVersionIsCopied() {
        final GitHubGetIssueArtifactResponseWithVersionsVersion fixture =
                IssuesCatalogFixtures.getIssueArtifactResponseWithVersionsVersion();

        assertThat(GitHubGetIssueArtifactResponseWithVersionsVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetIssueArtifactResponseWithVersionsVersionActorIsCopied() {
        final GitHubGetIssueArtifactResponseWithVersionsVersionActor fixture =
                IssuesCatalogFixtures.getIssueArtifactResponseWithVersionsVersionActor();

        assertThat(GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueArtifactIsCopied() {
        final GitHubIssueArtifact fixture = IssuesCatalogFixtures.issueArtifact();

        assertThat(GitHubIssueArtifactBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueArtifactCreatorIsCopied() {
        final GitHubIssueArtifactCreator fixture = IssuesCatalogFixtures.issueArtifactCreator();

        assertThat(GitHubIssueArtifactCreatorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueArtifactUpdatedByActorIsCopied() {
        final GitHubIssueArtifactUpdatedByActor fixture = IssuesCatalogFixtures.issueArtifactUpdatedByActor();

        assertThat(GitHubIssueArtifactUpdatedByActorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueEventIsCopied() {
        final GitHubIssueEvent fixture = IssuesCatalogFixtures.issueEvent();

        assertThat(GitHubIssueEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueEventDismissedReviewIsCopied() {
        final GitHubIssueEventDismissedReview fixture = IssuesCatalogFixtures.issueEventDismissedReview();

        assertThat(GitHubIssueEventDismissedReviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueEventForIssueIsCopied() {
        final GitHubIssueEventForIssue fixture = IssuesCatalogFixtures.issueEventForIssue();

        assertThat(GitHubIssueEventForIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueEventIntentIsCopied() {
        final GitHubIssueEventIntent fixture = IssuesCatalogFixtures.issueEventIntent();

        assertThat(GitHubIssueEventIntentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueEventLabelIsCopied() {
        final GitHubIssueEventLabel fixture = IssuesCatalogFixtures.issueEventLabel();

        assertThat(GitHubIssueEventLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueEventMilestoneIsCopied() {
        final GitHubIssueEventMilestone fixture = IssuesCatalogFixtures.issueEventMilestone();

        assertThat(GitHubIssueEventMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueEventProjectCardIsCopied() {
        final GitHubIssueEventProjectCard fixture = IssuesCatalogFixtures.issueEventProjectCard();

        assertThat(GitHubIssueEventProjectCardBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueEventRenameIsCopied() {
        final GitHubIssueEventRename fixture = IssuesCatalogFixtures.issueEventRename();

        assertThat(GitHubIssueEventRenameBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueReferenceIsCopied() {
        final GitHubIssueReference fixture = IssuesCatalogFixtures.issueReference();

        assertThat(GitHubIssueReferenceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueReferenceIssueTypeIsCopied() {
        final GitHubIssueReferenceIssueType fixture = IssuesCatalogFixtures.issueReferenceIssueType();

        assertThat(GitHubIssueReferenceIssueTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSuggestionIsCopied() {
        final GitHubIssueSuggestion fixture = IssuesCatalogFixtures.issueSuggestion();

        assertThat(GitHubIssueSuggestionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTypeWebhookIsCopied() {
        final GitHubIssueTypeWebhook fixture = IssuesCatalogFixtures.issueTypeWebhook();

        assertThat(GitHubIssueTypeWebhookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueUpdateIsCopied() {
        final GitHubIssueUpdate fixture = IssuesCatalogFixtures.issueUpdate();

        assertThat(GitHubIssueUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueUpdateAssigneeSuggestionIsCopied() {
        final GitHubIssueUpdateAssigneeSuggestion fixture = IssuesCatalogFixtures.issueUpdateAssigneeSuggestion();

        assertThat(GitHubIssueUpdateAssigneeSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueUpdateFieldSuggestionIsCopied() {
        final GitHubIssueUpdateFieldSuggestion fixture = IssuesCatalogFixtures.issueUpdateFieldSuggestion();

        assertThat(GitHubIssueUpdateFieldSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueUpdateLabelSuggestionIsCopied() {
        final GitHubIssueUpdateLabelSuggestion fixture = IssuesCatalogFixtures.issueUpdateLabelSuggestion();

        assertThat(GitHubIssueUpdateLabelSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueUpdateStateSuggestionIsCopied() {
        final GitHubIssueUpdateStateSuggestion fixture = IssuesCatalogFixtures.issueUpdateStateSuggestion();

        assertThat(GitHubIssueUpdateStateSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueUpdateSuggestionsIsCopied() {
        final GitHubIssueUpdateSuggestions fixture = IssuesCatalogFixtures.issueUpdateSuggestions();

        assertThat(GitHubIssueUpdateSuggestionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueUpdateTypeSuggestionIsCopied() {
        final GitHubIssueUpdateTypeSuggestion fixture = IssuesCatalogFixtures.issueUpdateTypeSuggestion();

        assertThat(GitHubIssueUpdateTypeSuggestionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCommentsFilterIsCopied() {
        final GitHubListCommentsFilter fixture = IssuesCatalogFixtures.listCommentsFilter();

        assertThat(GitHubListCommentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCommentsForRepoFilterIsCopied() {
        final GitHubListCommentsForRepoFilter fixture = IssuesCatalogFixtures.listCommentsForRepoFilter();

        assertThat(GitHubListCommentsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListEventsForTimelineFilterIsCopied() {
        final GitHubListEventsForTimelineFilter fixture = IssuesCatalogFixtures.listEventsForTimelineFilter();

        assertThat(GitHubListEventsForTimelineFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListIssueArtifactsFilterIsCopied() {
        final GitHubListIssueArtifactsFilter fixture = IssuesCatalogFixtures.listIssueArtifactsFilter();

        assertThat(GitHubListIssueArtifactsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListIssuesFilterIsCopied() {
        final GitHubListIssuesFilter fixture = IssuesCatalogFixtures.listIssuesFilter();

        assertThat(GitHubListIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListIssuesForAuthenticatedUserFilterIsCopied() {
        final GitHubListIssuesForAuthenticatedUserFilter fixture =
                IssuesCatalogFixtures.listIssuesForAuthenticatedUserFilter();

        assertThat(GitHubListIssuesForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListIssuesForOrgFilterIsCopied() {
        final GitHubListIssuesForOrgFilter fixture = IssuesCatalogFixtures.listIssuesForOrgFilter();

        assertThat(GitHubListIssuesForOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListIssuesForRepoFilterIsCopied() {
        final GitHubListIssuesForRepoFilter fixture = IssuesCatalogFixtures.listIssuesForRepoFilter();

        assertThat(GitHubListIssuesForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListMilestonesFilterIsCopied() {
        final GitHubListMilestonesFilter fixture = IssuesCatalogFixtures.listMilestonesFilter();

        assertThat(GitHubListMilestonesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSuggestionsFilterIsCopied() {
        final GitHubListSuggestionsFilter fixture = IssuesCatalogFixtures.listSuggestionsFilter();

        assertThat(GitHubListSuggestionsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLockIssuePayloadIsCopied() {
        final GitHubLockIssuePayload fixture = IssuesCatalogFixtures.lockIssuePayload();

        assertThat(GitHubLockIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveAssigneesPayloadIsCopied() {
        final GitHubRemoveAssigneesPayload fixture = IssuesCatalogFixtures.removeAssigneesPayload();

        assertThat(GitHubRemoveAssigneesPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveSubIssuePayloadIsCopied() {
        final GitHubRemoveSubIssuePayload fixture = IssuesCatalogFixtures.removeSubIssuePayload();

        assertThat(GitHubRemoveSubIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReprioritizeSubIssuePayloadIsCopied() {
        final GitHubReprioritizeSubIssuePayload fixture = IssuesCatalogFixtures.reprioritizeSubIssuePayload();

        assertThat(GitHubReprioritizeSubIssuePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetIssueFieldValueIsCopied() {
        final GitHubSetIssueFieldValue fixture = IssuesCatalogFixtures.setIssueFieldValue();

        assertThat(GitHubSetIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetIssueFieldValuesPayloadIsCopied() {
        final GitHubSetIssueFieldValuesPayload fixture = IssuesCatalogFixtures.setIssueFieldValuesPayload();

        assertThat(GitHubSetIssueFieldValuesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetLabelsLabelDetailsIsCopied() {
        final GitHubSetLabelsLabelDetails fixture = IssuesCatalogFixtures.setLabelsLabelDetails();

        assertThat(GitHubSetLabelsLabelDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetLabelsPayloadIsCopied() {
        final GitHubSetLabelsPayload fixture = IssuesCatalogFixtures.setLabelsPayload();

        assertThat(GitHubSetLabelsPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineCommitParentIsCopied() {
        final GitHubTimelineCommitParent fixture = IssuesCatalogFixtures.timelineCommitParent();

        assertThat(GitHubTimelineCommitParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineCommitTreeIsCopied() {
        final GitHubTimelineCommitTree fixture = IssuesCatalogFixtures.timelineCommitTree();

        assertThat(GitHubTimelineCommitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineEventIsCopied() {
        final GitHubTimelineEvent fixture = IssuesCatalogFixtures.timelineEvent();

        assertThat(GitHubTimelineEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineEventLinksIsCopied() {
        final GitHubTimelineEventLinks fixture = IssuesCatalogFixtures.timelineEventLinks();

        assertThat(GitHubTimelineEventLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineEventSourceIsCopied() {
        final GitHubTimelineEventSource fixture = IssuesCatalogFixtures.timelineEventSource();

        assertThat(GitHubTimelineEventSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineGitUserIsCopied() {
        final GitHubTimelineGitUser fixture = IssuesCatalogFixtures.timelineGitUser();

        assertThat(GitHubTimelineGitUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTimelineVerificationIsCopied() {
        final GitHubTimelineVerification fixture = IssuesCatalogFixtures.timelineVerification();

        assertThat(GitHubTimelineVerificationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCommentPayloadIsCopied() {
        final GitHubUpdateCommentPayload fixture = IssuesCatalogFixtures.updateCommentPayload();

        assertThat(GitHubUpdateCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueArtifactPayloadIsCopied() {
        final GitHubUpdateIssueArtifactPayload fixture = IssuesCatalogFixtures.updateIssueArtifactPayload();

        assertThat(GitHubUpdateIssueArtifactPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueAssigneeDetailsIsCopied() {
        final GitHubUpdateIssueAssigneeDetails fixture = IssuesCatalogFixtures.updateIssueAssigneeDetails();

        assertThat(GitHubUpdateIssueAssigneeDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueFieldValueIsCopied() {
        final GitHubUpdateIssueFieldValue fixture = IssuesCatalogFixtures.updateIssueFieldValue();

        assertThat(GitHubUpdateIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueLabelDetailsIsCopied() {
        final GitHubUpdateIssueLabelDetails fixture = IssuesCatalogFixtures.updateIssueLabelDetails();

        assertThat(GitHubUpdateIssueLabelDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssuePayloadIsCopied() {
        final GitHubUpdateIssuePayload fixture = IssuesCatalogFixtures.updateIssuePayload();

        assertThat(GitHubUpdateIssuePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueTypeDetailsIsCopied() {
        final GitHubUpdateIssueTypeDetails fixture = IssuesCatalogFixtures.updateIssueTypeDetails();

        assertThat(GitHubUpdateIssueTypeDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateLabelPayloadIsCopied() {
        final GitHubUpdateLabelPayload fixture = IssuesCatalogFixtures.updateLabelPayload();

        assertThat(GitHubUpdateLabelPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateMilestonePayloadIsCopied() {
        final GitHubUpdateMilestonePayload fixture = IssuesCatalogFixtures.updateMilestonePayload();

        assertThat(GitHubUpdateMilestonePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
