package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateOrUpdateFileContentsPayload(
        String message,
        String content,
        @Nullable String sha,
        @Nullable String branch,
        @Nullable GitHubFileContentsAuthor committer,
        @Nullable GitHubFileContentsAuthor author) {
    public GitHubCreateOrUpdateFileContentsPayload {
        requireNonNull(message, "message");
        requireNonNull(content, "content");
    }
}
