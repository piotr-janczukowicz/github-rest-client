package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubReviewCommentCopilotCodeReviewSource(
        GitHubReviewCommentCopilotCodeReviewSourceKind kind,
        String name,
        @Nullable String path,
        @Nullable String contributorId,
        @Nullable GitHubReviewCommentCopilotCodeReviewSourceScope scope,
        @Nullable String pluginName) {
    public GitHubReviewCommentCopilotCodeReviewSource {
        requireNonNull(kind, "kind");
        requireNonNull(name, "name");
    }
}
