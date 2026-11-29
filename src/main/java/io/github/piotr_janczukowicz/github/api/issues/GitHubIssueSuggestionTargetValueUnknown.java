package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubIssueSuggestionTargetValueUnknown(
        @JsonValue Object value) implements GitHubIssueSuggestionTargetValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubIssueSuggestionTargetValueUnknown {
        requireNonNull(value, "value");
    }
}
