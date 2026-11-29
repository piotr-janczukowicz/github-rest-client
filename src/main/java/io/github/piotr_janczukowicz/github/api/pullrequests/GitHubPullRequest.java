package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAutoMerge;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestBranchRef;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimpleLinks;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestStack;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestUpdateState;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequest(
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
        GitHubPullRequestUpdateState state,
        boolean locked,
        String title,
        GitHubSimpleUser user,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        List<GitHubPullRequestLabelItem> labels,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubMilestone milestone,
        @Nullable String activeLockReason,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant mergedAt,
        @Nullable List<GitHubSimpleUser> assignees,
        @Nullable List<GitHubSimpleUser> requestedReviewers,
        @Nullable List<GitHubTeamSimple> requestedTeams,
        GitHubPullRequestBranchRef head,
        GitHubPullRequestBranchRef base,
        @JsonProperty("_links") GitHubPullRequestSimpleLinks links,
        GitHubAuthorAssociation authorAssociation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubAutoMerge autoMerge,
        @Nullable GitHubPullRequestStack stack,
        @Nullable Boolean draft,
        boolean merged,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Boolean mergeable,
        @Nullable Boolean rebaseable,
        String mergeableState,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser mergedBy,
        int comments,
        int reviewComments,
        boolean maintainerCanModify,
        int commits,
        int additions,
        int deletions,
        int changedFiles) {
    public GitHubPullRequest {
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
        requireNonNull(user, "user");
        requireNonNull(labels, "labels");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(head, "head");
        requireNonNull(base, "base");
        requireNonNull(links, "links");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(mergeableState, "mergeableState");
    }
}
