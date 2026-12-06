package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateReviewCommentReplyPayload(String body) {
    public GitHubCreateReviewCommentReplyPayload {
        requireNonNull(body, "body");
    }
}
