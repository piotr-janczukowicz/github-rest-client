package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreatePullRequestPayload(
        @Nullable String title,
        String head,
        @Nullable String headRepo,
        String base,
        @Nullable String body,
        @Nullable Boolean maintainerCanModify,
        @Nullable Boolean draft,
        @Nullable Long issue) {
    public GitHubCreatePullRequestPayload {
        requireNonNull(head, "head");
        requireNonNull(base, "base");
        if (title == null && issue == null) {
            throw new IllegalArgumentException("at least one of title or issue is required");
        }
    }
}
