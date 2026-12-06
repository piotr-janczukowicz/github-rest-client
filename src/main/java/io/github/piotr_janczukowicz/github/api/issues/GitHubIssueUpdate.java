package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueComment;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueFieldValue;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueLabel;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssuePullRequest;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueState;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubSubIssuesSummary;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubIssueUpdate(
        long id,
        String nodeId,
        String url,
        String repositoryUrl,
        String labelsUrl,
        String commentsUrl,
        String eventsUrl,
        String htmlUrl,
        int number,
        GitHubIssueState state,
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
        @Nullable List<GitHubIssueFieldValue> issueFieldValues,
        @Nullable GitHubIssueUpdateSuggestions suggestions) {
    public GitHubIssueUpdate {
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
