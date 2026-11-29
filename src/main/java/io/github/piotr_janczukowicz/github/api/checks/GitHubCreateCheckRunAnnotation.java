package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateCheckRunAnnotation(
        String path,
        int startLine,
        int endLine,
        @Nullable Integer startColumn,
        @Nullable Integer endColumn,
        GitHubCreateCheckRunAnnotationLevel annotationLevel,
        String message,
        @Nullable String title,
        @Nullable String rawDetails) {
    public GitHubCreateCheckRunAnnotation {
        requireNonNull(path, "path");
        requireNonNull(annotationLevel, "annotationLevel");
        requireNonNull(message, "message");
        requireMaxLength(title, 255, "title");
    }
}
