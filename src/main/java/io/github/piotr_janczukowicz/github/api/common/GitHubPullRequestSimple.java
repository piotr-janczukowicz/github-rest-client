package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubPullRequestSimple(
        String url,
        long id,
        String nodeId,
        String htmlUrl,
        String diffUrl,
        String patchUrl,
        String issueUrl,
        String commitsUrl,
        String reviewCommentsUrl,
        String reviewCommentUrl,
        String commentsUrl,
        String statusesUrl,
        int number,
        String state,
        boolean locked,
        String title,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        List<GitHubPullRequestLabel> labels,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubMilestone milestone,
        @Nullable String activeLockReason,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant mergedAt,
        @Nullable List<GitHubSimpleUser> assignees,
        @Nullable List<GitHubSimpleUser> requestedReviewers,
        @Nullable List<GitHubTeam> requestedTeams,
        GitHubPullRequestBranchRef head,
        GitHubPullRequestBranchRef base,
        @JsonProperty("_links") GitHubPullRequestSimpleLinks links,
        GitHubAuthorAssociation authorAssociation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubAutoMerge autoMerge,
        @Nullable GitHubPullRequestStack stack,
        @Nullable Boolean draft)
        implements GitHubProjectItemContent {
    public GitHubPullRequestSimple {
        requireNonNull(url, "url");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(diffUrl, "diffUrl");
        requireNonNull(patchUrl, "patchUrl");
        requireNonNull(issueUrl, "issueUrl");
        requireNonNull(commitsUrl, "commitsUrl");
        requireNonNull(reviewCommentsUrl, "reviewCommentsUrl");
        requireNonNull(reviewCommentUrl, "reviewCommentUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(labels, "labels");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(head, "head");
        requireNonNull(base, "base");
        requireNonNull(links, "links");
        requireNonNull(authorAssociation, "authorAssociation");
    }
}
