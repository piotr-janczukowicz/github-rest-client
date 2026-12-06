package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateReviewCommentPayload(String body) {
    public GitHubUpdateReviewCommentPayload {
        requireNonNull(body, "body");
    }
}
