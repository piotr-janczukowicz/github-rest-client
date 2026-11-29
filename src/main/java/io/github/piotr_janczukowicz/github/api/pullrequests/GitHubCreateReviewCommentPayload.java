package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSubjectType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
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
        requireNotBlank(body, "body");
        requireNotBlank(commitId, "commitId");
        requireNotBlank(path, "path");
    }
}
