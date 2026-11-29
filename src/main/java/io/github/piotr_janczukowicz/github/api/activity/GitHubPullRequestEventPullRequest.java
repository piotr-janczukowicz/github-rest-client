package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAutoMerge;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestLabel;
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
public record GitHubPullRequestEventPullRequest(
        long id,
        int number,
        String url,
        GitHubPullRequestEventPullRequestRef head,
        GitHubPullRequestEventPullRequestRef base,
        @Nullable String nodeId,
        @Nullable String htmlUrl,
        @Nullable String diffUrl,
        @Nullable String patchUrl,
        @Nullable String issueUrl,
        @Nullable String commitsUrl,
        @Nullable String reviewCommentsUrl,
        @Nullable String reviewCommentUrl,
        @Nullable String commentsUrl,
        @Nullable String statusesUrl,
        @Nullable GitHubPullRequestUpdateState state,
        @Nullable Boolean locked,
        @Nullable String title,
        @Nullable GitHubSimpleUser user,
        @Nullable String body,
        @Nullable List<GitHubPullRequestLabel> labels,
        @Nullable GitHubMilestone milestone,
        @Nullable String activeLockReason,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant closedAt,
        @Nullable Instant mergedAt,
        @Nullable List<GitHubSimpleUser> assignees,
        @Nullable List<GitHubSimpleUser> requestedReviewers,
        @Nullable List<GitHubTeamSimple> requestedTeams,
        @JsonProperty("_links") @Nullable GitHubPullRequestSimpleLinks links,
        @Nullable GitHubAuthorAssociation authorAssociation,
        @Nullable GitHubAutoMerge autoMerge,
        @Nullable GitHubPullRequestStack stack,
        @Nullable Boolean draft,
        @Nullable Boolean merged,
        @Nullable Boolean mergeable,
        @Nullable Boolean rebaseable,
        @Nullable String mergeableState,
        @Nullable GitHubSimpleUser mergedBy,
        @Nullable Integer comments,
        @Nullable Integer reviewComments,
        @Nullable Boolean maintainerCanModify,
        @Nullable Integer commits,
        @Nullable Integer additions,
        @Nullable Integer deletions,
        @Nullable Integer changedFiles) {
    public GitHubPullRequestEventPullRequest {
        requireNonNull(url, "url");
        requireNonNull(head, "head");
        requireNonNull(base, "base");
    }
}
