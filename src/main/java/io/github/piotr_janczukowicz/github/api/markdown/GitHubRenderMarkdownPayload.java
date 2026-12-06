package io.github.piotr_janczukowicz.github.api.markdown;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRenderMarkdownPayload(
        String text,
        @Nullable GitHubMarkdownMode mode,
        @Nullable String context) {
    public GitHubRenderMarkdownPayload {
        requireNonNull(text, "text");
    }
}
