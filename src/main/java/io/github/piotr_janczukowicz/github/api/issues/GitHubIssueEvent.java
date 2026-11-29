package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueEvent(
        long id,
        String nodeId,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser actor,
        String event,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitUrl,
        Instant createdAt,
        @Nullable GitHubIssue issue,
        @Nullable GitHubIssueEventLabel label,
        @Nullable GitHubSimpleUser assignee,
        @Nullable GitHubSimpleUser assigner,
        @Nullable GitHubSimpleUser reviewRequester,
        @Nullable GitHubSimpleUser requestedReviewer,
        @Nullable GitHubTeam requestedTeam,
        @Nullable GitHubIssueEventDismissedReview dismissedReview,
        @Nullable GitHubIssueEventMilestone milestone,
        @Nullable GitHubIssueEventProjectCard projectCard,
        @Nullable GitHubIssueEventRename rename,
        @Nullable GitHubIssueTypeWebhook issueType,
        @Nullable GitHubIssueTypeWebhook prevIssueType,
        @Nullable GitHubIssueReference subIssue,
        @Nullable GitHubIssueReference parentIssue,
        @Nullable GitHubIssueReference blockedBy,
        @Nullable GitHubIssueReference blocking,
        @Nullable GitHubIssueEventIntent intent,
        @Nullable GitHubAuthorAssociation authorAssociation,
        @Nullable String lockReason,
        @Nullable GitHubIntegration performedViaGithubApp) {
    public GitHubIssueEvent {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(event, "event");
        requireNonNull(createdAt, "createdAt");
    }
}
