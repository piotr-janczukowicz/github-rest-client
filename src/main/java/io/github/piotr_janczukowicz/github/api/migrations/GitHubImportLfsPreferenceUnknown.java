package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

@Deprecated
public record GitHubImportLfsPreferenceUnknown(@JsonValue Object value) implements GitHubImportLfsPreference {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubImportLfsPreferenceUnknown {
        requireNonNull(value, "value");
    }
}
