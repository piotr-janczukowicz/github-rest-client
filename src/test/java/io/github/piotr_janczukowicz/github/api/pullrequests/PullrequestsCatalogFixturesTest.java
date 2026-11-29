package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestsCatalogFixturesTest {

    @Test
    void addPullRequestsToStackPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddPullRequestsToStackPayload fixture = PullrequestsCatalogFixtures.addPullRequestsToStackPayload();

        assertThat(GitHubAddPullRequestsToStackPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotCodeReviewRequest_shouldEqualItsBuilderCopy() {
        final GitHubCopilotCodeReviewRequest fixture = PullrequestsCatalogFixtures.copilotCodeReviewRequest();

        assertThat(GitHubCopilotCodeReviewRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createPullRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePullRequestPayload fixture = PullrequestsCatalogFixtures.createPullRequestPayload();

        assertThat(GitHubCreatePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createPullRequestStackPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePullRequestStackPayload fixture = PullrequestsCatalogFixtures.createPullRequestStackPayload();

        assertThat(GitHubCreatePullRequestStackPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createReviewCommentItemPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateReviewCommentItemPayload fixture =
                PullrequestsCatalogFixtures.createReviewCommentItemPayload();

        assertThat(GitHubCreateReviewCommentItemPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createReviewCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateReviewCommentPayload fixture = PullrequestsCatalogFixtures.createReviewCommentPayload();

        assertThat(GitHubCreateReviewCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createReviewCommentReplyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateReviewCommentReplyPayload fixture =
                PullrequestsCatalogFixtures.createReviewCommentReplyPayload();

        assertThat(GitHubCreateReviewCommentReplyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createReviewPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateReviewPayload fixture = PullrequestsCatalogFixtures.createReviewPayload();

        assertThat(GitHubCreateReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dismissReviewPayload_shouldEqualItsBuilderCopy() {
        final GitHubDismissReviewPayload fixture = PullrequestsCatalogFixtures.dismissReviewPayload();

        assertThat(GitHubDismissReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getAgentMergeEnrollmentResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetAgentMergeEnrollmentResponse fixture =
                PullrequestsCatalogFixtures.getAgentMergeEnrollmentResponse();

        assertThat(GitHubGetAgentMergeEnrollmentResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getAgentMergeEnrollmentResponseUser_shouldEqualItsBuilderCopy() {
        final GitHubGetAgentMergeEnrollmentResponseUser fixture =
                PullrequestsCatalogFixtures.getAgentMergeEnrollmentResponseUser();

        assertThat(GitHubGetAgentMergeEnrollmentResponseUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listPullRequestStacksFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPullRequestStacksFilter fixture = PullrequestsCatalogFixtures.listPullRequestStacksFilter();

        assertThat(GitHubListPullRequestStacksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listPullRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPullRequestsFilter fixture = PullrequestsCatalogFixtures.listPullRequestsFilter();

        assertThat(GitHubListPullRequestsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listPullReviewCommentsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPullReviewCommentsFilter fixture = PullrequestsCatalogFixtures.listPullReviewCommentsFilter();

        assertThat(GitHubListPullReviewCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoReviewCommentsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepoReviewCommentsFilter fixture = PullrequestsCatalogFixtures.listRepoReviewCommentsFilter();

        assertThat(GitHubListRepoReviewCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void mergePullRequestAsyncPayload_shouldEqualItsBuilderCopy() {
        final GitHubMergePullRequestAsyncPayload fixture = PullrequestsCatalogFixtures.mergePullRequestAsyncPayload();

        assertThat(GitHubMergePullRequestAsyncPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void mergePullRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubMergePullRequestPayload fixture = PullrequestsCatalogFixtures.mergePullRequestPayload();

        assertThat(GitHubMergePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequest_shouldEqualItsBuilderCopy() {
        final GitHubPullRequest fixture = PullrequestsCatalogFixtures.pullRequest();

        assertThat(GitHubPullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestBranchUpdateResult_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestBranchUpdateResult fixture = PullrequestsCatalogFixtures.pullRequestBranchUpdateResult();

        assertThat(GitHubPullRequestBranchUpdateResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestLabelItem_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestLabelItem fixture = PullrequestsCatalogFixtures.pullRequestLabelItem();

        assertThat(GitHubPullRequestLabelItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestMergeAsyncResult_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestMergeAsyncResult fixture = PullrequestsCatalogFixtures.pullRequestMergeAsyncResult();

        assertThat(GitHubPullRequestMergeAsyncResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestMergeAsyncResultDetailsAccepted_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestMergeAsyncResultDetailsAccepted fixture =
                PullrequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsAccepted();

        assertThat(GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestMergeAsyncResultDetailsMerged_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestMergeAsyncResultDetailsMerged fixture =
                PullrequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsMerged();

        assertThat(GitHubPullRequestMergeAsyncResultDetailsMergedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestMergeAsyncResultDetailsMessage_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestMergeAsyncResultDetailsMessage fixture =
                PullrequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsMessage();

        assertThat(GitHubPullRequestMergeAsyncResultDetailsMessageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestMergeResult_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestMergeResult fixture = PullrequestsCatalogFixtures.pullRequestMergeResult();

        assertThat(GitHubPullRequestMergeResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestReview_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReview fixture = PullrequestsCatalogFixtures.pullRequestReview();

        assertThat(GitHubPullRequestReviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewLinks_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewLinks fixture = PullrequestsCatalogFixtures.pullRequestReviewLinks();

        assertThat(GitHubPullRequestReviewLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewRequest_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewRequest fixture = PullrequestsCatalogFixtures.pullRequestReviewRequest();

        assertThat(GitHubPullRequestReviewRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestStackDetail_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestStackDetail fixture = PullrequestsCatalogFixtures.pullRequestStackDetail();

        assertThat(GitHubPullRequestStackDetailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestStackMinimal_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestStackMinimal fixture = PullrequestsCatalogFixtures.pullRequestStackMinimal();

        assertThat(GitHubPullRequestStackMinimalBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestStackMinimalPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestStackMinimalPullRequest fixture =
                PullrequestsCatalogFixtures.pullRequestStackMinimalPullRequest();

        assertThat(GitHubPullRequestStackMinimalPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestStackMinimalPullRequestHead_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestStackMinimalPullRequestHead fixture =
                PullrequestsCatalogFixtures.pullRequestStackMinimalPullRequestHead();

        assertThat(GitHubPullRequestStackMinimalPullRequestHeadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestStackPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestStackPullRequest fixture = PullrequestsCatalogFixtures.pullRequestStackPullRequest();

        assertThat(GitHubPullRequestStackPullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestStackRefBase_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestStackRefBase fixture = PullrequestsCatalogFixtures.pullRequestStackRefBase();

        assertThat(GitHubPullRequestStackRefBaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void putAgentMergeEnrollmentPayload_shouldEqualItsBuilderCopy() {
        final GitHubPutAgentMergeEnrollmentPayload fixture =
                PullrequestsCatalogFixtures.putAgentMergeEnrollmentPayload();

        assertThat(GitHubPutAgentMergeEnrollmentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void putAgentMergeEnrollmentResponse_shouldEqualItsBuilderCopy() {
        final GitHubPutAgentMergeEnrollmentResponse fixture =
                PullrequestsCatalogFixtures.putAgentMergeEnrollmentResponse();

        assertThat(GitHubPutAgentMergeEnrollmentResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void putAgentMergeEnrollmentResponseUser_shouldEqualItsBuilderCopy() {
        final GitHubPutAgentMergeEnrollmentResponseUser fixture =
                PullrequestsCatalogFixtures.putAgentMergeEnrollmentResponseUser();

        assertThat(GitHubPutAgentMergeEnrollmentResponseUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void removeReviewersPayload_shouldEqualItsBuilderCopy() {
        final GitHubRemoveReviewersPayload fixture = PullrequestsCatalogFixtures.removeReviewersPayload();

        assertThat(GitHubRemoveReviewersPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void requestCopilotCodeReviewPayload_shouldEqualItsBuilderCopy() {
        final GitHubRequestCopilotCodeReviewPayload fixture =
                PullrequestsCatalogFixtures.requestCopilotCodeReviewPayload();

        assertThat(GitHubRequestCopilotCodeReviewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void requestReviewersPayload_shouldEqualItsBuilderCopy() {
        final GitHubRequestReviewersPayload fixture = PullrequestsCatalogFixtures.requestReviewersPayload();

        assertThat(GitHubRequestReviewersPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void rerequestReviewersPayload_shouldEqualItsBuilderCopy() {
        final GitHubRerequestReviewersPayload fixture = PullrequestsCatalogFixtures.rerequestReviewersPayload();

        assertThat(GitHubRerequestReviewersPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewComment_shouldEqualItsBuilderCopy() {
        final GitHubReviewComment fixture = PullrequestsCatalogFixtures.reviewComment();

        assertThat(GitHubReviewCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reviewCommentCopilotCodeReviewSource_shouldEqualItsBuilderCopy() {
        final GitHubReviewCommentCopilotCodeReviewSource fixture =
                PullrequestsCatalogFixtures.reviewCommentCopilotCodeReviewSource();

        assertThat(GitHubReviewCommentCopilotCodeReviewSourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void submitReviewPayload_shouldEqualItsBuilderCopy() {
        final GitHubSubmitReviewPayload fixture = PullrequestsCatalogFixtures.submitReviewPayload();

        assertThat(GitHubSubmitReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePullRequestBranchPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePullRequestBranchPayload fixture =
                PullrequestsCatalogFixtures.updatePullRequestBranchPayload();

        assertThat(GitHubUpdatePullRequestBranchPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePullRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePullRequestPayload fixture = PullrequestsCatalogFixtures.updatePullRequestPayload();

        assertThat(GitHubUpdatePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateReviewCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateReviewCommentPayload fixture = PullrequestsCatalogFixtures.updateReviewCommentPayload();

        assertThat(GitHubUpdateReviewCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateReviewPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateReviewPayload fixture = PullrequestsCatalogFixtures.updateReviewPayload();

        assertThat(GitHubUpdateReviewPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
