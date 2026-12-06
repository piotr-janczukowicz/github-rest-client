package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateLabelPayload(
        String name, @Nullable String color, @Nullable String description) {
    public GitHubCreateLabelPayload {
        requireNonNull(name, "name");
    }
}
