package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueEventForIssue(
        long id,
        String nodeId,
        String url,
        GitHubSimpleUser actor,
        String event,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitUrl,

        Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIntegration performedViaGithubApp,
        @Nullable GitHubIssueEventLabel label,
        @Nullable GitHubIssueEventIntent intent,
        @Nullable GitHubSimpleUser assignee,
        @Nullable GitHubSimpleUser assigner,
        @Nullable GitHubIssueEventMilestone milestone,
        @Nullable GitHubIssueEventRename rename,
        @Nullable GitHubSimpleUser reviewRequester,
        @Nullable GitHubTeam requestedTeam,
        @Nullable GitHubSimpleUser requestedReviewer,
        @Nullable GitHubIssueEventDismissedReview dismissedReview,
        @Nullable String lockReason,
        @Nullable GitHubIssueEventProjectCard projectCard,
        @Nullable GitHubIssueTypeWebhook issueType,
        @Nullable GitHubIssueTypeWebhook prevIssueType,
        @Nullable GitHubIssueReference subIssue,
        @Nullable GitHubIssueReference parentIssue,
        @Nullable GitHubIssueReference blockedBy,
        @Nullable GitHubIssueReference blocking) {
    public GitHubIssueEventForIssue {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(actor, "actor");
        requireNonNull(event, "event");
        requireNonNull(createdAt, "createdAt");
    }
}
