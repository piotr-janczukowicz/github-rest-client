package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSubjectType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateReviewCommentPayload(
        String body,
        String commitId,
        String path,
        @Deprecated @Nullable Integer position,
        @Nullable GitHubPullRequestReviewCommentSide side,
        @Nullable Integer line,
        @Nullable Integer startLine,
        @Nullable GitHubPullRequestReviewCommentStartSide startSide,
        @Nullable Long inReplyTo,
        @Nullable GitHubPullRequestReviewCommentSubjectType subjectType) {
    public GitHubCreateReviewCommentPayload {
        requireNonNull(body, "body");
        requireNonNull(commitId, "commitId");
        requireNonNull(path, "path");
    }
}
