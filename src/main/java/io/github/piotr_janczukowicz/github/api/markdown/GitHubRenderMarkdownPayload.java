package io.github.piotr_janczukowicz.github.api.markdown;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRenderMarkdownPayload(
        String text,
        @Nullable GitHubMarkdownMode mode,
        @Nullable String context) {
    public GitHubRenderMarkdownPayload {
        requireNonNull(text, "text");
    }
}
