package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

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
public record GitHubPullRequestReviewComment(
        @Nullable Boolean isCopilotCodeReview,
        @Nullable GitHubPullRequestReviewCommentCopilotCodeReviewSeverity copilotCodeReviewSeverity,
        @Nullable List<GitHubPullRequestReviewCommentCopilotCodeReviewSource> copilotCodeReviewSources,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long pullRequestReviewId,
        long id,
        String nodeId,
        String diffHunk,
        String path,
        @Nullable Integer position,
        @Nullable Integer originalPosition,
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
        @Nullable Integer startLine,
        @Nullable Integer originalStartLine,
        @Nullable GitHubPullRequestReviewCommentSide startSide,
        @Nullable Integer line,
        @Nullable Integer originalLine,
        @Nullable GitHubPullRequestReviewCommentSide side,
        @Nullable GitHubPullRequestReviewCommentSubjectType subjectType,
        @Nullable GitHubReactionRollup reactions,
        @Nullable String bodyHtml,
        @Nullable String bodyText)
        implements GitHubTimelineComment {
    public GitHubPullRequestReviewComment {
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
