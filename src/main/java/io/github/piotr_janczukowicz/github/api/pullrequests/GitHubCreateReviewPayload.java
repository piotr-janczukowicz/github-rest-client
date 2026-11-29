package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateReviewPayload(
        @Nullable String commitId,
        @Nullable String body,
        @Nullable GitHubPullRequestReviewEvent event,
        @Nullable List<GitHubCreateReviewCommentItemPayload> comments) {
    public GitHubCreateReviewPayload {
        comments = ListUtils.copy(comments);
    }
}
