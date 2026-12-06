package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateLabelPayload(
        @Nullable String newName,
        @Nullable String color,
        @Nullable String description,
        @Nullable Boolean archived) {}
