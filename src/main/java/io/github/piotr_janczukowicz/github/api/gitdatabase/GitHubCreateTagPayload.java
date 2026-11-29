package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateTagPayload(
        String tag,
        String message,
        String object,
        GitHubCreateTagType type,
        @Nullable GitHubCreateTagTagger tagger) {
    public GitHubCreateTagPayload {
        requireNonNull(tag, "tag");
        requireNonNull(message, "message");
        requireNonNull(object, "object");
        requireNonNull(type, "type");
    }
}
