package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentLinks;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSubjectType;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReviewComment(
        @Nullable Boolean isCopilotCodeReview,
        @Nullable GitHubReviewCommentCopilotCodeReviewSeverity copilotCodeReviewSeverity,
        @Nullable List<GitHubReviewCommentCopilotCodeReviewSource> copilotCodeReviewSources,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long pullRequestReviewId,
        long id,
        String nodeId,
        String diffHunk,
        String path,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer position,
        int originalPosition,
        String commitId,
        String originalCommitId,
        @Nullable Long inReplyToId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user,
        String body,
        Instant createdAt,
        Instant updatedAt,
        String htmlUrl,
        String pullRequestUrl,
        GitHubAuthorAssociation authorAssociation,
        @JsonProperty("_links") GitHubPullRequestReviewCommentLinks links,
        @Nullable String bodyText,
        @Nullable String bodyHtml,
        @Nullable GitHubReactionRollup reactions,
        @Nullable GitHubPullRequestReviewCommentSide side,
        @Nullable GitHubPullRequestReviewCommentSide startSide,
        @Nullable Integer line,
        @Nullable Integer originalLine,
        @Nullable Integer startLine,
        @Nullable Integer originalStartLine,
        @Nullable GitHubPullRequestReviewCommentSubjectType subjectType) {
    public GitHubReviewComment {
        requireSizeAtMost(copilotCodeReviewSources, 16, "copilotCodeReviewSources");
        requireNonNull(url, "url");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(diffHunk, "diffHunk");
        requireNonNull(path, "path");
        requireNonNull(commitId, "commitId");
        requireNonNull(originalCommitId, "originalCommitId");
        requireNonNull(body, "body");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(pullRequestUrl, "pullRequestUrl");
        requireNonNull(authorAssociation, "authorAssociation");
        requireNonNull(links, "links");
    }
}
