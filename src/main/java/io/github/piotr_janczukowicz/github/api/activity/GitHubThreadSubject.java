package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubThreadSubject(
        String title,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String latestCommentUrl,
        String type) {
    public GitHubThreadSubject {
        requireNonNull(title, "title");
        requireNonNull(type, "type");
    }
}
