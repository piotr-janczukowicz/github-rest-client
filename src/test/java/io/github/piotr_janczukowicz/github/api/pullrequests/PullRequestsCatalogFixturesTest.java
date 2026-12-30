package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAddPullRequestsToStackPayloadIsCopied() {
        final GitHubAddPullRequestsToStackPayload fixture = PullRequestsCatalogFixtures.addPullRequestsToStackPayload();

        assertThat(GitHubAddPullRequestsToStackPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotCodeReviewRequestIsCopied() {
        final GitHubCopilotCodeReviewRequest fixture = PullRequestsCatalogFixtures.copilotCodeReviewRequest();

        assertThat(GitHubCopilotCodeReviewRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdatePullRequestArtifactPayloadIsCopied() {
        final GitHubCreateOrUpdatePullRequestArtifactPayload fixture =
                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload();

        assertThat(GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePullRequestPayloadIsCopied() {
        final GitHubCreatePullRequestPayload fixture = PullRequestsCatalogFixtures.createPullRequestPayload();

        assertThat(GitHubCreatePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePullRequestStackPayloadIsCopied() {
        final GitHubCreatePullRequestStackPayload fixture = PullRequestsCatalogFixtures.createPullRequestStackPayload();

        assertThat(GitHubCreatePullRequestStackPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateReviewCommentItemPayloadIsCopied() {
        final GitHubCreateReviewCommentItemPayload fixture =
                PullRequestsCatalogFixtures.createReviewCommentItemPayload();

        assertThat(GitHubCreateReviewCommentItemPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateReviewCommentPayloadIsCopied() {
        final GitHubCreateReviewCommentPayload fixture = PullRequestsCatalogFixtures.createReviewCommentPayload();

        assertThat(GitHubCreateReviewCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateReviewCommentReplyPayloadIsCopied() {
        final GitHubCreateReviewCommentReplyPayload fixture =
                PullRequestsCatalogFixtures.createReviewCommentReplyPayload();

        assertThat(GitHubCreateReviewCommentReplyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateReviewPayloadIsCopied() {
        final GitHubCreateReviewPayload fixture = PullRequestsCatalogFixtures.createReviewPayload();

        assertThat(GitHubCreateReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDismissReviewPayloadIsCopied() {
        final GitHubDismissReviewPayload fixture = PullRequestsCatalogFixtures.dismissReviewPayload();

        assertThat(GitHubDismissReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAgentMergeEnrollmentResponseIsCopied() {
        final GitHubGetAgentMergeEnrollmentResponse fixture =
                PullRequestsCatalogFixtures.getAgentMergeEnrollmentResponse();

        assertThat(GitHubGetAgentMergeEnrollmentResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAgentMergeEnrollmentResponseUserIsCopied() {
        final GitHubGetAgentMergeEnrollmentResponseUser fixture =
                PullRequestsCatalogFixtures.getAgentMergeEnrollmentResponseUser();

        assertThat(GitHubGetAgentMergeEnrollmentResponseUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetPullRequestArtifactResponseIsCopied() {
        final GitHubGetPullRequestArtifactResponse fixture =
                PullRequestsCatalogFixtures.getPullRequestArtifactResponse();

        assertThat(GitHubGetPullRequestArtifactResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPullRequestArtifactsFilterIsCopied() {
        final GitHubListPullRequestArtifactsFilter fixture =
                PullRequestsCatalogFixtures.listPullRequestArtifactsFilter();

        assertThat(GitHubListPullRequestArtifactsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPullRequestStacksFilterIsCopied() {
        final GitHubListPullRequestStacksFilter fixture = PullRequestsCatalogFixtures.listPullRequestStacksFilter();

        assertThat(GitHubListPullRequestStacksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPullRequestsFilterIsCopied() {
        final GitHubListPullRequestsFilter fixture = PullRequestsCatalogFixtures.listPullRequestsFilter();

        assertThat(GitHubListPullRequestsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPullReviewCommentsFilterIsCopied() {
        final GitHubListPullReviewCommentsFilter fixture = PullRequestsCatalogFixtures.listPullReviewCommentsFilter();

        assertThat(GitHubListPullReviewCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoReviewCommentsFilterIsCopied() {
        final GitHubListRepoReviewCommentsFilter fixture = PullRequestsCatalogFixtures.listRepoReviewCommentsFilter();

        assertThat(GitHubListRepoReviewCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergePullRequestAsyncPayloadIsCopied() {
        final GitHubMergePullRequestAsyncPayload fixture = PullRequestsCatalogFixtures.mergePullRequestAsyncPayload();

        assertThat(GitHubMergePullRequestAsyncPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergePullRequestPayloadIsCopied() {
        final GitHubMergePullRequestPayload fixture = PullRequestsCatalogFixtures.mergePullRequestPayload();

        assertThat(GitHubMergePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestIsCopied() {
        final GitHubPullRequest fixture = PullRequestsCatalogFixtures.pullRequest();

        assertThat(GitHubPullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestArtifactIsCopied() {
        final GitHubPullRequestArtifact fixture = PullRequestsCatalogFixtures.pullRequestArtifact();

        assertThat(GitHubPullRequestArtifactBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestArtifactCreatorIsCopied() {
        final GitHubPullRequestArtifactCreator fixture = PullRequestsCatalogFixtures.pullRequestArtifactCreator();

        assertThat(GitHubPullRequestArtifactCreatorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestArtifactUpdatedByActorIsCopied() {
        final GitHubPullRequestArtifactUpdatedByActor fixture =
                PullRequestsCatalogFixtures.pullRequestArtifactUpdatedByActor();

        assertThat(GitHubPullRequestArtifactUpdatedByActorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestBranchUpdateResultIsCopied() {
        final GitHubPullRequestBranchUpdateResult fixture = PullRequestsCatalogFixtures.pullRequestBranchUpdateResult();

        assertThat(GitHubPullRequestBranchUpdateResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLabelItemIsCopied() {
        final GitHubPullRequestLabelItem fixture = PullRequestsCatalogFixtures.pullRequestLabelItem();

        assertThat(GitHubPullRequestLabelItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMergeAsyncResultIsCopied() {
        final GitHubPullRequestMergeAsyncResult fixture = PullRequestsCatalogFixtures.pullRequestMergeAsyncResult();

        assertThat(GitHubPullRequestMergeAsyncResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMergeAsyncResultDetailsAcceptedIsCopied() {
        final GitHubPullRequestMergeAsyncResultDetailsAccepted fixture =
                PullRequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsAccepted();

        assertThat(GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMergeAsyncResultDetailsMergedIsCopied() {
        final GitHubPullRequestMergeAsyncResultDetailsMerged fixture =
                PullRequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsMerged();

        assertThat(GitHubPullRequestMergeAsyncResultDetailsMergedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMergeAsyncResultDetailsMessageIsCopied() {
        final GitHubPullRequestMergeAsyncResultDetailsMessage fixture =
                PullRequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsMessage();

        assertThat(GitHubPullRequestMergeAsyncResultDetailsMessageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMergeResultIsCopied() {
        final GitHubPullRequestMergeResult fixture = PullRequestsCatalogFixtures.pullRequestMergeResult();

        assertThat(GitHubPullRequestMergeResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewIsCopied() {
        final GitHubPullRequestReview fixture = PullRequestsCatalogFixtures.pullRequestReview();

        assertThat(GitHubPullRequestReviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewLinksIsCopied() {
        final GitHubPullRequestReviewLinks fixture = PullRequestsCatalogFixtures.pullRequestReviewLinks();

        assertThat(GitHubPullRequestReviewLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewRequestIsCopied() {
        final GitHubPullRequestReviewRequest fixture = PullRequestsCatalogFixtures.pullRequestReviewRequest();

        assertThat(GitHubPullRequestReviewRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStackDetailIsCopied() {
        final GitHubPullRequestStackDetail fixture = PullRequestsCatalogFixtures.pullRequestStackDetail();

        assertThat(GitHubPullRequestStackDetailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStackMinimalIsCopied() {
        final GitHubPullRequestStackMinimal fixture = PullRequestsCatalogFixtures.pullRequestStackMinimal();

        assertThat(GitHubPullRequestStackMinimalBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStackMinimalPullRequestIsCopied() {
        final GitHubPullRequestStackMinimalPullRequest fixture =
                PullRequestsCatalogFixtures.pullRequestStackMinimalPullRequest();

        assertThat(GitHubPullRequestStackMinimalPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStackMinimalPullRequestHeadIsCopied() {
        final GitHubPullRequestStackMinimalPullRequestHead fixture =
                PullRequestsCatalogFixtures.pullRequestStackMinimalPullRequestHead();

        assertThat(GitHubPullRequestStackMinimalPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStackPullRequestIsCopied() {
        final GitHubPullRequestStackPullRequest fixture = PullRequestsCatalogFixtures.pullRequestStackPullRequest();

        assertThat(GitHubPullRequestStackPullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStackRefBaseIsCopied() {
        final GitHubPullRequestStackRefBase fixture = PullRequestsCatalogFixtures.pullRequestStackRefBase();

        assertThat(GitHubPullRequestStackRefBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPutAgentMergeEnrollmentPayloadIsCopied() {
        final GitHubPutAgentMergeEnrollmentPayload fixture =
                PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload();

        assertThat(GitHubPutAgentMergeEnrollmentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPutAgentMergeEnrollmentResponseIsCopied() {
        final GitHubPutAgentMergeEnrollmentResponse fixture =
                PullRequestsCatalogFixtures.putAgentMergeEnrollmentResponse();

        assertThat(GitHubPutAgentMergeEnrollmentResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPutAgentMergeEnrollmentResponseUserIsCopied() {
        final GitHubPutAgentMergeEnrollmentResponseUser fixture =
                PullRequestsCatalogFixtures.putAgentMergeEnrollmentResponseUser();

        assertThat(GitHubPutAgentMergeEnrollmentResponseUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveReviewersPayloadIsCopied() {
        final GitHubRemoveReviewersPayload fixture = PullRequestsCatalogFixtures.removeReviewersPayload();

        assertThat(GitHubRemoveReviewersPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequestCopilotCodeReviewPayloadIsCopied() {
        final GitHubRequestCopilotCodeReviewPayload fixture =
                PullRequestsCatalogFixtures.requestCopilotCodeReviewPayload();

        assertThat(GitHubRequestCopilotCodeReviewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRequestReviewersPayloadIsCopied() {
        final GitHubRequestReviewersPayload fixture = PullRequestsCatalogFixtures.requestReviewersPayload();

        assertThat(GitHubRequestReviewersPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRerequestReviewersPayloadIsCopied() {
        final GitHubRerequestReviewersPayload fixture = PullRequestsCatalogFixtures.rerequestReviewersPayload();

        assertThat(GitHubRerequestReviewersPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewCommentIsCopied() {
        final GitHubReviewComment fixture = PullRequestsCatalogFixtures.reviewComment();

        assertThat(GitHubReviewCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewCommentCopilotCodeReviewSourceIsCopied() {
        final GitHubReviewCommentCopilotCodeReviewSource fixture =
                PullRequestsCatalogFixtures.reviewCommentCopilotCodeReviewSource();

        assertThat(GitHubReviewCommentCopilotCodeReviewSourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubmitReviewPayloadIsCopied() {
        final GitHubSubmitReviewPayload fixture = PullRequestsCatalogFixtures.submitReviewPayload();

        assertThat(GitHubSubmitReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestArtifactPayloadIsCopied() {
        final GitHubUpdatePullRequestArtifactPayload fixture =
                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload();

        assertThat(GitHubUpdatePullRequestArtifactPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestBranchPayloadIsCopied() {
        final GitHubUpdatePullRequestBranchPayload fixture =
                PullRequestsCatalogFixtures.updatePullRequestBranchPayload();

        assertThat(GitHubUpdatePullRequestBranchPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestPayloadIsCopied() {
        final GitHubUpdatePullRequestPayload fixture = PullRequestsCatalogFixtures.updatePullRequestPayload();

        assertThat(GitHubUpdatePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateReviewCommentPayloadIsCopied() {
        final GitHubUpdateReviewCommentPayload fixture = PullRequestsCatalogFixtures.updateReviewCommentPayload();

        assertThat(GitHubUpdateReviewCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateReviewPayloadIsCopied() {
        final GitHubUpdateReviewPayload fixture = PullRequestsCatalogFixtures.updateReviewPayload();

        assertThat(GitHubUpdateReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
