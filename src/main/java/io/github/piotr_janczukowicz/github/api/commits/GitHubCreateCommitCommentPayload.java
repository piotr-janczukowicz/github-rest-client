package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateCommitCommentPayload(
        String body,
        @Nullable String path,
        @Nullable Integer position,
        @Nullable Integer line) {
    public GitHubCreateCommitCommentPayload {
        requireNonNull(body, "body");
    }
}
