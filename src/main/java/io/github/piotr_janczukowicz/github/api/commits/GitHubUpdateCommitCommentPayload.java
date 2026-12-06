package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateCommitCommentPayload(String body) {
    public GitHubUpdateCommitCommentPayload {
        requireNonNull(body, "body");
    }
}
