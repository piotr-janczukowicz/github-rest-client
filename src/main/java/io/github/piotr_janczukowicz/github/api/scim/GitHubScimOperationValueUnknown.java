package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubScimOperationValueUnknown(@JsonValue Object value) implements GitHubScimOperationValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubScimOperationValueUnknown {
        requireNonNull(value, "value");
    }
}
