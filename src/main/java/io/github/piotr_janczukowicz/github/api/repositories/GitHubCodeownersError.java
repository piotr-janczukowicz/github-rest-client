package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeownersError(
        int line,
        int column,
        @Nullable String source,
        String kind,
        @Nullable String suggestion,
        String message,
        String path) {
    public GitHubCodeownersError {
        requireNonNull(kind, "kind");
        requireNonNull(message, "message");
        requireNonNull(path, "path");
    }
}
