package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCvssScore(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String vectorString,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Double score) {
    public GitHubCvssScore {
        requireBetween(score, 0.0, 10.0, "score");
    }
}
