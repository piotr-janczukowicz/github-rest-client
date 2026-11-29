package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubIssue(
        long id,
        String nodeId,
        String url,
        String repositoryUrl,
        String labelsUrl,
        String commentsUrl,
        String eventsUrl,
        String htmlUrl,
        int number,
        String state,
        @Nullable GitHubIssueStatus status,
        @Nullable GitHubIssueStateReason stateReason,
        String title,
        @Nullable String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user,
        List<GitHubIssueLabel> labels,
        @Nullable List<GitHubSimpleUser> assignees,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubMilestone milestone,
        boolean locked,
        @Nullable String activeLockReason,
        int comments,
        @Nullable GitHubIssuePullRequest pullRequest,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        Instant createdAt,
        Instant updatedAt,
        @Nullable Boolean draft,
        @Nullable GitHubSimpleUser closedBy,
        @Nullable String bodyHtml,
        @Nullable String bodyText,
        @Nullable String timelineUrl,
        @Nullable GitHubIssueType type,
        @Nullable GitHubRepository repository,
        @Nullable GitHubIntegration performedViaGithubApp,
        @Nullable GitHubAuthorAssociation authorAssociation,
        @Nullable GitHubReactionRollup reactions,
        @Nullable GitHubSubIssuesSummary subIssuesSummary,
        @Nullable String parentIssueUrl,
        @Nullable GitHubIssueComment pinnedComment,
        @Nullable GitHubIssueDependenciesSummary issueDependenciesSummary,
        @Nullable List<GitHubIssueFieldValue> issueFieldValues)
        implements GitHubProjectItemContent {
    public GitHubIssue {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(repositoryUrl, "repositoryUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(labels, "labels");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
