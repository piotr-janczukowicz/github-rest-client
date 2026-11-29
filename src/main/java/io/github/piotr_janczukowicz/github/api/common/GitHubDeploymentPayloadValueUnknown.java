package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubDeploymentPayloadValueUnknown(@JsonValue Object value) implements GitHubDeploymentPayloadValue {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubDeploymentPayloadValueUnknown {
        requireNonNull(value, "value");
    }
}
