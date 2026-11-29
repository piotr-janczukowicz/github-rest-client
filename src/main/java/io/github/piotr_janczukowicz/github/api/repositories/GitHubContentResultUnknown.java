package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubContentResultUnknown(@JsonValue Object value) implements GitHubContentResult {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubContentResultUnknown {
        requireNonNull(value, "value");
    }
}
