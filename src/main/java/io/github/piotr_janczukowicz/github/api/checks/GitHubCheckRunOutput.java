package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCheckRunOutput(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String title,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String summary,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String text,
        int annotationsCount,
        String annotationsUrl) {
    public GitHubCheckRunOutput {
        requireNonNull(annotationsUrl, "annotationsUrl");
    }
}
