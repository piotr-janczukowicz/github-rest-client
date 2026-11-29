package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueCommentMinimized;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueCommentPinnedComment;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubTimelineComment;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTimelineEvent(
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String url,
        @Nullable GitHubSimpleUser actor,
        @Nullable String event,
        @Nullable String commitId,
        @Nullable String commitUrl,

        @Nullable Instant createdAt,

        @Nullable GitHubIntegration performedViaGithubApp,
        @Nullable GitHubIssueEventLabel label,
        @Nullable GitHubIssueEventIntent intent,
        @Nullable GitHubIssueEventMilestone milestone,
        @Nullable GitHubIssueEventRename rename,
        @Nullable GitHubSimpleUser reviewRequester,
        @Nullable GitHubTeam requestedTeam,
        @Nullable GitHubSimpleUser requestedReviewer,
        @Nullable GitHubIssueEventDismissedReview dismissedReview,
        @Nullable String lockReason,
        @Nullable GitHubIssueEventProjectCard projectCard,
        @Nullable String body,
        @Nullable String bodyText,
        @Nullable String bodyHtml,
        @Nullable String htmlUrl,
        @Nullable GitHubSimpleUser user,
        @Nullable Instant updatedAt,
        @Nullable String issueUrl,
        @Nullable GitHubAuthorAssociation authorAssociation,
        @Nullable GitHubReactionRollup reactions,
        @Nullable GitHubIssueCommentPinnedComment pin,
        @Nullable GitHubIssueCommentMinimized minimized,
        @Nullable GitHubTimelineEventSource source,
        @Nullable String sha,
        @Nullable GitHubTimelineGitUser author,
        @Nullable GitHubTimelineGitUser committer,
        @Nullable String message,
        @Nullable GitHubTimelineCommitTree tree,
        @Nullable List<GitHubTimelineCommitParent> parents,
        @Nullable GitHubTimelineVerification verification,
        @Nullable String state,
        @Nullable String pullRequestUrl,
        @JsonProperty("_links") @Nullable GitHubTimelineEventLinks links,
        @Nullable Instant submittedAt,
        @Nullable List<GitHubTimelineComment> comments,
        @Nullable GitHubSimpleUser assignee,
        @Nullable String stateReason,
        @Nullable GitHubIssueTypeWebhook issueType,
        @Nullable GitHubIssueTypeWebhook prevIssueType,
        @Nullable GitHubIssueReference subIssue,
        @Nullable GitHubIssueReference parentIssue,
        @Nullable GitHubIssueReference blockedBy,
        @Nullable GitHubIssueReference blocking) {}
