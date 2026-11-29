package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubIssueUpdateFieldSuggestionValueUnknown(
        @JsonValue Object value) implements GitHubIssueUpdateFieldSuggestionValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubIssueUpdateFieldSuggestionValueUnknown {
        requireNonNull(value, "value");
    }
}
