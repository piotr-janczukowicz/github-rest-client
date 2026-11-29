package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubIssueFieldValueValueUnknown(@JsonValue Object value) implements GitHubIssueFieldValueValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubIssueFieldValueValueUnknown {
        requireNonNull(value, "value");
    }
}
