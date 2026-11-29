package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateReviewCommentItemPayload(
        String path,
        @Nullable Integer position,
        String body,
        @Nullable Integer line,
        @Nullable String side,
        @Nullable Integer startLine,
        @Nullable String startSide) {
    public GitHubCreateReviewCommentItemPayload {
        requireNotBlank(path, "path");
        requireNotBlank(body, "body");
    }
}
