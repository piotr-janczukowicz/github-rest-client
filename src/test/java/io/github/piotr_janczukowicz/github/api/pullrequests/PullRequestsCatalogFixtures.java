package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSubjectType;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestUpdateState;
import java.time.Instant;
import java.util.List;

public final class PullRequestsCatalogFixtures {

    private PullRequestsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAddPullRequestsToStackPayload addPullRequestsToStackPayload() {
        return GitHubAddPullRequestsToStackPayloadBuilder.builder()
                .pullRequests(List.of(1))
                .build();
    }

    public static GitHubCopilotCodeReviewRequest copilotCodeReviewRequest() {
        return GitHubCopilotCodeReviewRequestBuilder.builder()
                .nodeId("RRR_kwDOAA")
                .state(GitHubCopilotCodeReviewRequestState.PENDING)
                .build();
    }

    public static GitHubCreateOrUpdatePullRequestArtifactPayload createOrUpdatePullRequestArtifactPayload() {
        return GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder()
                .type(GitHubCreateOrUpdatePullRequestArtifactType.GENERIC)
                .body("body")
                .commitOid("0000000000000000000000000000000000000000")
                .build();
    }

    public static GitHubCreatePullRequestPayload createPullRequestPayload() {
        return GitHubCreatePullRequestPayloadBuilder.builder()
                .title("title")
                .head("head")
                .headRepo("octo-org/octo-repo")
                .base("base")
                .body("body")
                .maintainerCanModify(true)
                .draft(true)
                .build();
    }

    public static GitHubCreatePullRequestStackPayload createPullRequestStackPayload() {
        return GitHubCreatePullRequestStackPayloadBuilder.builder()
                .pullRequests(List.of(1, 2))
                .build();
    }

    public static GitHubCreateReviewCommentItemPayload createReviewCommentItemPayload() {
        return GitHubCreateReviewCommentItemPayloadBuilder.builder()
                .path("path")
                .position(1)
                .body("body")
                .line(1)
                .side("RIGHT")
                .startLine(1)
                .startSide("LEFT")
                .build();
    }

    public static GitHubCreateReviewCommentPayload createReviewCommentPayload() {
        return GitHubCreateReviewCommentPayloadBuilder.builder()
                .body("body")
                .commitId("commit_id")
                .path("path")
                .position(1)
                .side(GitHubPullRequestReviewCommentSide.LEFT)
                .line(1)
                .startLine(1)
                .startSide(GitHubPullRequestReviewCommentStartSide.LEFT)
                .inReplyTo(3_000_000_000L)
                .subjectType(GitHubPullRequestReviewCommentSubjectType.LINE)
                .build();
    }

    public static GitHubCreateReviewCommentReplyPayload createReviewCommentReplyPayload() {
        return GitHubCreateReviewCommentReplyPayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitHubCreateReviewPayload createReviewPayload() {
        return GitHubCreateReviewPayloadBuilder.builder()
                .commitId("commit_id")
                .body("body")
                .event(GitHubPullRequestReviewEvent.APPROVE)
                .comments(List.of(createReviewCommentItemPayload()))
                .build();
    }

    public static GitHubDismissReviewPayload dismissReviewPayload() {
        return GitHubDismissReviewPayloadBuilder.builder()
                .message("message")
                .event(GitHubDismissReviewEvent.DISMISS)
                .build();
    }

    public static GitHubGetAgentMergeEnrollmentResponse getAgentMergeEnrollmentResponse() {
        return GitHubGetAgentMergeEnrollmentResponseBuilder.builder()
                .allowedActions(List.of(GitHubGetAgentMergeEnrollmentResponseAllowedAction.FIX_CI))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(getAgentMergeEnrollmentResponseUser())
                .build();
    }

    public static GitHubGetAgentMergeEnrollmentResponseUser getAgentMergeEnrollmentResponseUser() {
        return GitHubGetAgentMergeEnrollmentResponseUserBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetPullRequestArtifactResponse getPullRequestArtifactResponse() {
        return GitHubGetPullRequestArtifactResponseBuilder.builder()
                .artifact(pullRequestArtifact())
                .versions(List.of(CommonCatalogFixtures.pullRequestArtifactVersion()))
                .hasNextPage(true)
                .build();
    }

    public static GitHubListPullRequestArtifactsFilter listPullRequestArtifactsFilter() {
        return GitHubListPullRequestArtifactsFilterBuilder.builder()
                .commitOid("current")
                .build();
    }

    public static GitHubListPullRequestStacksFilter listPullRequestStacksFilter() {
        return GitHubListPullRequestStacksFilterBuilder.builder().pullRequest(1).build();
    }

    public static GitHubListPullRequestsFilter listPullRequestsFilter() {
        return GitHubListPullRequestsFilterBuilder.builder()
                .state(GitHubListPullRequestsState.OPEN)
                .head("head")
                .base("base")
                .sort(GitHubListPullRequestsSort.CREATED)
                .direction(GitHubListPullRequestsDirection.ASC)
                .build();
    }

    public static GitHubListPullReviewCommentsFilter listPullReviewCommentsFilter() {
        return GitHubListPullReviewCommentsFilterBuilder.builder()
                .sort(GitHubListPullReviewCommentsSort.CREATED)
                .direction(GitHubListPullRequestsDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListRepoReviewCommentsFilter listRepoReviewCommentsFilter() {
        return GitHubListRepoReviewCommentsFilterBuilder.builder()
                .sort(GitHubListRepoReviewCommentsSort.CREATED)
                .direction(GitHubListPullRequestsDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubMergePullRequestAsyncPayload mergePullRequestAsyncPayload() {
        return GitHubMergePullRequestAsyncPayloadBuilder.builder()
                .commitTitle("commit_title")
                .commitMessage("commit_message")
                .sha("sha")
                .mergeMethod(GitHubPullRequestMergeMethod.MERGE)
                .mergeAction(GitHubPullRequestMergeAsyncAction.DEFAULT)
                .bypassRules(true)
                .build();
    }

    public static GitHubMergePullRequestPayload mergePullRequestPayload() {
        return GitHubMergePullRequestPayloadBuilder.builder()
                .commitTitle("commit_title")
                .commitMessage("commit_message")
                .sha("sha")
                .mergeMethod(GitHubPullRequestMergeMethod.MERGE)
                .build();
    }

    public static GitHubPullRequest pullRequest() {
        return GitHubPullRequestBuilder.builder()
                .url("https://api.github.com/repos/octocat/Hello-World/pulls/1347")
                .id(3_000_000_000L)
                .nodeId("MDExOlB1bGxSZXF1ZXN0MQ==")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/1347")
                .diffUrl("https://github.com/octocat/Hello-World/pull/1347.diff")
                .patchUrl("https://github.com/octocat/Hello-World/pull/1347.patch")
                .issueUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347")
                .commitsUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1347/commits")
                .reviewCommentsUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1347/comments")
                .reviewCommentUrl("https://api.github.com/repos/octocat/Hello-World/pulls/comments{/number}")
                .commentsUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347/comments")
                .statusesUrl(
                        "https://api.github.com/repos/octocat/Hello-World/statuses/6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .number(1)
                .state(GitHubPullRequestUpdateState.OPEN)
                .locked(true)
                .title("Amazing new feature")
                .user(CommonCatalogFixtures.simpleUser())
                .body("Please pull these awesome changes")
                .labels(List.of(pullRequestLabelItem()))
                .milestone(CommonCatalogFixtures.milestone())
                .activeLockReason("too heated")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .requestedReviewers(List.of(CommonCatalogFixtures.simpleUser()))
                .requestedTeams(List.of(CommonCatalogFixtures.teamSimple()))
                .head(CommonCatalogFixtures.pullRequestBranchRef())
                .base(CommonCatalogFixtures.pullRequestBranchRef())
                .links(CommonCatalogFixtures.pullRequestSimpleLinks())
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .autoMerge(CommonCatalogFixtures.autoMerge())
                .stack(CommonCatalogFixtures.pullRequestStack())
                .draft(true)
                .merged(true)
                .mergeable(true)
                .rebaseable(true)
                .mergeableState("clean")
                .mergedBy(CommonCatalogFixtures.simpleUser())
                .comments(1)
                .reviewComments(1)
                .maintainerCanModify(true)
                .commits(1)
                .additions(1)
                .deletions(1)
                .changedFiles(1)
                .build();
    }

    public static GitHubPullRequestArtifact pullRequestArtifact() {
        return GitHubPullRequestArtifactBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .name("test-results")
                .type("generic")
                .body("## Results\n\nAll tests passed.")
                .creator(pullRequestArtifactCreator())
                .updatedByActor(pullRequestArtifactUpdatedByActor())
                .commitOid("6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPullRequestArtifactCreator pullRequestArtifactCreator() {
        return GitHubPullRequestArtifactCreatorBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubPullRequestArtifactUpdatedByActor pullRequestArtifactUpdatedByActor() {
        return GitHubPullRequestArtifactUpdatedByActorBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubPullRequestBranchUpdateResult pullRequestBranchUpdateResult() {
        return GitHubPullRequestBranchUpdateResultBuilder.builder()
                .message("message")
                .url("url")
                .build();
    }

    public static GitHubPullRequestLabelItem pullRequestLabelItem() {
        return GitHubPullRequestLabelItemBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .name("name")
                .description("description")
                .color("color")
                .isDefault(true)
                .archivedBy(CommonCatalogFixtures.simpleUser())
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPullRequestMergeAsyncResult pullRequestMergeAsyncResult() {
        return GitHubPullRequestMergeAsyncResultBuilder.builder()
                .status(GitHubPullRequestMergeAsyncStatus.PENDING)
                .details(pullRequestMergeAsyncResultDetailsMessage())
                .build();
    }

    public static GitHubPullRequestMergeAsyncResultDetailsAccepted pullRequestMergeAsyncResultDetailsAccepted() {
        return GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder.builder()
                .message("message")
                .uuid("uuid")
                .mergeMethod(GitHubPullRequestMergeAsyncMethod.DEFAULT)
                .mergeAction(GitHubPullRequestMergeAsyncAction.DEFAULT)
                .expectedHeadSha("expected_head_sha")
                .bypassRules(true)
                .build();
    }

    public static GitHubPullRequestMergeAsyncResultDetailsMerged pullRequestMergeAsyncResultDetailsMerged() {
        return GitHubPullRequestMergeAsyncResultDetailsMergedBuilder.builder()
                .message("message")
                .sha("sha")
                .build();
    }

    public static GitHubPullRequestMergeAsyncResultDetailsMessage pullRequestMergeAsyncResultDetailsMessage() {
        return GitHubPullRequestMergeAsyncResultDetailsMessageBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubPullRequestMergeResult pullRequestMergeResult() {
        return GitHubPullRequestMergeResultBuilder.builder()
                .sha("sha")
                .merged(true)
                .message("message")
                .build();
    }

    public static GitHubPullRequestReview pullRequestReview() {
        return GitHubPullRequestReviewBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDE3OlB1bGxSZXF1ZXN0UmV2aWV3ODA=")
                .user(CommonCatalogFixtures.simpleUser())
                .body("This looks great.")
                .state(GitHubPullRequestReviewState.APPROVED)
                .isCopilotCodeReview(true)
                .copilotCodeReviewEffort("copilot_code_review_effort")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/12#pullrequestreview-80")
                .pullRequestUrl("https://api.github.com/repos/octocat/Hello-World/pulls/12")
                .links(pullRequestReviewLinks())
                .submittedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .commitId("54bb654c9e6025347f57900a4a5c2313a96b8035")
                .bodyHtml("body_html")
                .bodyText("body_text")
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .build();
    }

    public static GitHubPullRequestReviewLinks pullRequestReviewLinks() {
        return GitHubPullRequestReviewLinksBuilder.builder()
                .html(CommonCatalogFixtures.link())
                .pullRequest(CommonCatalogFixtures.link())
                .build();
    }

    public static GitHubPullRequestReviewRequest pullRequestReviewRequest() {
        return GitHubPullRequestReviewRequestBuilder.builder()
                .users(List.of(CommonCatalogFixtures.simpleUser()))
                .teams(List.of(CommonCatalogFixtures.team()))
                .build();
    }

    public static GitHubPullRequestStackDetail pullRequestStackDetail() {
        return GitHubPullRequestStackDetailBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .nodeId("node_id")
                .url("url")
                .base(pullRequestStackRefBase())
                .open(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pullRequests(List.of(pullRequestStackPullRequest()))
                .build();
    }

    public static GitHubPullRequestStackMinimal pullRequestStackMinimal() {
        return GitHubPullRequestStackMinimalBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .nodeId("node_id")
                .url("url")
                .base(pullRequestStackRefBase())
                .open(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pullRequests(List.of(pullRequestStackMinimalPullRequest()))
                .build();
    }

    public static GitHubPullRequestStackMinimalPullRequest pullRequestStackMinimalPullRequest() {
        return GitHubPullRequestStackMinimalPullRequestBuilder.builder()
                .number(1)
                .state(GitHubPullRequestStackState.OPEN)
                .draft(true)
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .head(pullRequestStackMinimalPullRequestHead())
                .build();
    }

    public static GitHubPullRequestStackMinimalPullRequestHead pullRequestStackMinimalPullRequestHead() {
        return GitHubPullRequestStackMinimalPullRequestHeadBuilder.builder()
                .ref("ref")
                .sha("sha")
                .build();
    }

    public static GitHubPullRequestStackPullRequest pullRequestStackPullRequest() {
        return GitHubPullRequestStackPullRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .url("url")
                .head(CommonCatalogFixtures.pullRequestMinimalRef())
                .base(CommonCatalogFixtures.pullRequestMinimalRef())
                .nodeId("node_id")
                .title("title")
                .state(GitHubPullRequestStackState.OPEN)
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .htmlUrl("html_url")
                .user(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubPullRequestStackRefBase pullRequestStackRefBase() {
        return GitHubPullRequestStackRefBaseBuilder.builder().ref("ref").build();
    }

    public static GitHubPutAgentMergeEnrollmentPayload putAgentMergeEnrollmentPayload() {
        return GitHubPutAgentMergeEnrollmentPayloadBuilder.builder()
                .allowedActions(List.of(GitHubPutAgentMergeEnrollmentAllowedAction.FIX_CI))
                .build();
    }

    public static GitHubPutAgentMergeEnrollmentResponse putAgentMergeEnrollmentResponse() {
        return GitHubPutAgentMergeEnrollmentResponseBuilder.builder()
                .allowedActions(List.of(GitHubPutAgentMergeEnrollmentResponseAllowedAction.FIX_CI))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(putAgentMergeEnrollmentResponseUser())
                .build();
    }

    public static GitHubPutAgentMergeEnrollmentResponseUser putAgentMergeEnrollmentResponseUser() {
        return GitHubPutAgentMergeEnrollmentResponseUserBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubRemoveReviewersPayload removeReviewersPayload() {
        return GitHubRemoveReviewersPayloadBuilder.builder()
                .reviewers(List.of("reviewer"))
                .teamReviewers(List.of("team_reviewer"))
                .build();
    }

    public static GitHubRequestCopilotCodeReviewPayload requestCopilotCodeReviewPayload() {
        return GitHubRequestCopilotCodeReviewPayloadBuilder.builder()
                .reviewEffort("review_effort")
                .build();
    }

    public static GitHubRequestReviewersPayload requestReviewersPayload() {
        return GitHubRequestReviewersPayloadBuilder.builder()
                .reviewers(List.of("reviewer"))
                .build();
    }

    public static GitHubRerequestReviewersPayload rerequestReviewersPayload() {
        return GitHubRerequestReviewersPayloadBuilder.builder()
                .reviewers(List.of("reviewer"))
                .build();
    }

    public static GitHubReviewComment reviewComment() {
        return GitHubReviewCommentBuilder.builder()
                .isCopilotCodeReview(true)
                .copilotCodeReviewSeverity(GitHubReviewCommentCopilotCodeReviewSeverity.LOW)
                .copilotCodeReviewSources(List.of(reviewCommentCopilotCodeReviewSource()))
                .url("https://api.github.com/repos/octocat/Hello-World/pulls/comments/1")
                .pullRequestReviewId(3_000_000_000L)
                .id(3_000_000_000L)
                .nodeId("MDI0OlB1bGxSZXF1ZXN0UmV2aWV3Q29tbWVudDEw")
                .diffHunk("@@ -16,33 +16,40 @@ public class Connection : IConnection...")
                .path("file1.txt")
                .position(1)
                .originalPosition(1)
                .commitId("6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .originalCommitId("9c48853fa3dc5c1c3d6f1f1cd1f2743e72652840")
                .inReplyToId(3_000_000_000L)
                .user(CommonCatalogFixtures.simpleUser())
                .body("Great stuff")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("https://github.com/octocat/Hello-World/pull/1#discussion-diff-1")
                .pullRequestUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1")
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .links(CommonCatalogFixtures.pullRequestReviewCommentLinks())
                .bodyText("body_text")
                .bodyHtml("body_html")
                .reactions(CommonCatalogFixtures.reactionRollup())
                .side(GitHubPullRequestReviewCommentSide.LEFT)
                .startSide(GitHubPullRequestReviewCommentSide.LEFT)
                .line(1)
                .originalLine(1)
                .startLine(1)
                .originalStartLine(1)
                .subjectType(GitHubPullRequestReviewCommentSubjectType.LINE)
                .build();
    }

    public static GitHubReviewCommentCopilotCodeReviewSource reviewCommentCopilotCodeReviewSource() {
        return GitHubReviewCommentCopilotCodeReviewSourceBuilder.builder()
                .kind(GitHubReviewCommentCopilotCodeReviewSourceKind.SKILL)
                .name("name")
                .path("path")
                .contributorId("contributor_id")
                .scope(GitHubReviewCommentCopilotCodeReviewSourceScope.REPOSITORY)
                .pluginName("plugin_name")
                .build();
    }

    public static GitHubSubmitReviewPayload submitReviewPayload() {
        return GitHubSubmitReviewPayloadBuilder.builder()
                .body("body")
                .event(GitHubPullRequestReviewEvent.APPROVE)
                .build();
    }

    public static GitHubUpdatePullRequestArtifactPayload updatePullRequestArtifactPayload() {
        return GitHubUpdatePullRequestArtifactPayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitHubUpdatePullRequestBranchPayload updatePullRequestBranchPayload() {
        return GitHubUpdatePullRequestBranchPayloadBuilder.builder()
                .expectedHeadSha("expected_head_sha")
                .build();
    }

    public static GitHubUpdatePullRequestPayload updatePullRequestPayload() {
        return GitHubUpdatePullRequestPayloadBuilder.builder()
                .title("title")
                .body("body")
                .state(GitHubPullRequestUpdateState.OPEN)
                .base("base")
                .maintainerCanModify(true)
                .build();
    }

    public static GitHubUpdateReviewCommentPayload updateReviewCommentPayload() {
        return GitHubUpdateReviewCommentPayloadBuilder.builder().body("body").build();
    }

    public static GitHubUpdateReviewPayload updateReviewPayload() {
        return GitHubUpdateReviewPayloadBuilder.builder().body("body").build();
    }
}
