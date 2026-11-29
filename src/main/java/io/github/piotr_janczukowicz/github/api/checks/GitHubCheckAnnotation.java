package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCheckAnnotation(
        String path,
        int startLine,
        int endLine,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer startColumn,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer endColumn,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String annotationLevel,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String title,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String message,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String rawDetails,
        String blobHref) {
    public GitHubCheckAnnotation {
        requireNonNull(path, "path");
        requireNonNull(blobHref, "blobHref");
    }
}
