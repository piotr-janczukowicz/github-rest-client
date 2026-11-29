package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReviewCustomGatesForRunPayload(
        String environmentName,
        @Nullable String comment,
        @Nullable GitHubReviewCustomGatesState state) {
    public GitHubReviewCustomGatesForRunPayload {
        requireNonNull(environmentName, "environmentName");
        if (comment == null && state == null) {
            throw new IllegalArgumentException("at least one of comment or state is required");
        }
    }
}
