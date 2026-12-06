package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateReviewCommentItemPayload(
        String path,
        @Nullable Integer position,
        String body,
        @Nullable Integer line,
        @Nullable String side,
        @Nullable Integer startLine,
        @Nullable String startSide) {
    public GitHubCreateReviewCommentItemPayload {
        requireNonNull(path, "path");
        requireNonNull(body, "body");
    }
}
