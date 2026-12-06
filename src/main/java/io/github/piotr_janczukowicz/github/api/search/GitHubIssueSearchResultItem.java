package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueComment;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueFieldValue;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueState;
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
public record GitHubIssueSearchResultItem(
        @Nullable GitHubIssueSearchResultItemStatus status,
        String url,
        String repositoryUrl,
        String labelsUrl,
        String commentsUrl,
        String eventsUrl,
        String htmlUrl,
        long id,
        String nodeId,
        int number,
        String title,
        boolean locked,
        @Nullable String activeLockReason,
        @Nullable List<GitHubSimpleUser> assignees,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user,
        List<GitHubIssueSearchResultItemLabel> labels,
        @Nullable GitHubSubIssuesSummary subIssuesSummary,
        @Nullable String parentIssueUrl,
        @Nullable GitHubIssueDependenciesSummary issueDependenciesSummary,
        @Nullable List<GitHubIssueFieldValue> issueFieldValues,
        GitHubIssueState state,
        @Nullable String stateReason,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubMilestone milestone,
        int comments,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        @Nullable List<GitHubSearchTextMatchItem> textMatches,
        @Nullable GitHubIssueSearchResultItemPullRequest pullRequest,
        @Nullable String body,
        double score,
        GitHubAuthorAssociation authorAssociation,
        @Nullable Boolean draft,
        @Nullable GitHubRepository repository,
        @Nullable String bodyHtml,
        @Nullable String bodyText,
        @Nullable String timelineUrl,
        @Nullable GitHubIssueType type,
        @Nullable GitHubIntegration performedViaGithubApp,
        @Nullable GitHubIssueComment pinnedComment,
        @Nullable GitHubReactionRollup reactions) {
    public GitHubIssueSearchResultItem {
        requireNonNull(url, "url");
        requireNonNull(repositoryUrl, "repositoryUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(title, "title");
        requireNonNull(labels, "labels");
        requireNonNull(state, "state");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(authorAssociation, "authorAssociation");
    }
}
