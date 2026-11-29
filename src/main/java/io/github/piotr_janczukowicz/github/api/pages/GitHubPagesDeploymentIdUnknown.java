package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubPagesDeploymentIdUnknown(@JsonValue Object value) implements GitHubPagesDeploymentId {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubPagesDeploymentIdUnknown {
        requireNonNull(value, "value");
    }
}
