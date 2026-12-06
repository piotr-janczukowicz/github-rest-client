package io.github.piotr_janczukowicz.github.api.reactions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateReactionForReleasePayload(GitHubReleaseReactionContent content) {
    public GitHubCreateReactionForReleasePayload {
        requireNonNull(content, "content");
    }
}
