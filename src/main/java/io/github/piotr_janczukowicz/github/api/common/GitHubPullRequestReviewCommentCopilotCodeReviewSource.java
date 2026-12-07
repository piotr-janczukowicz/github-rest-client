package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPullRequestReviewCommentCopilotCodeReviewSource(
        GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind kind,
        String name,
        @Nullable String path,
        @Nullable String contributorId,
        @Nullable GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope scope,
        @Nullable String pluginName) {
    public GitHubPullRequestReviewCommentCopilotCodeReviewSource {
        requireNonNull(kind, "kind");
        requireNonNull(name, "name");
    }
}
