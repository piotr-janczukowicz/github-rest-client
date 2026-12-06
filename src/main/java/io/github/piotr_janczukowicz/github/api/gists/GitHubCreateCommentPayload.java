package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateCommentPayload(String body) {
    public GitHubCreateCommentPayload {
        requireNonNull(body, "body");
        requireMaxLength(body, 65_535, "body");
    }
}
