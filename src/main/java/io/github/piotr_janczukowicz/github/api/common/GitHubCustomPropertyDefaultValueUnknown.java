package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.List;

public record GitHubCustomPropertyDefaultValueUnknown(
        @JsonValue Object value) implements GitHubCustomPropertyDefaultValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubCustomPropertyDefaultValueUnknown {
        requireNonNull(value, "value");
    }

    @Override
    public List<String> values() {
        return List.of();
    }
}
