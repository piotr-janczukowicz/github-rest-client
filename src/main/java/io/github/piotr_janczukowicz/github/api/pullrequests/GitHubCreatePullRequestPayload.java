package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.rejectBlank;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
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
        rejectBlank(title, "title");
        requireNotBlank(head, "head");
        requireNotBlank(base, "base");
        if (title == null && issue == null) {
            throw new IllegalArgumentException("at least one of title or issue is required");
        }
    }
}
