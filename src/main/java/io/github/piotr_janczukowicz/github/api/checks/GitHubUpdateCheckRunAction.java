package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateCheckRunAction(String label, String description, String identifier) {
    public GitHubUpdateCheckRunAction {
        requireNonNull(label, "label");
        requireMaxLength(label, 20, "label");
        requireNonNull(description, "description");
        requireMaxLength(description, 40, "description");
        requireNonNull(identifier, "identifier");
        requireMaxLength(identifier, 20, "identifier");
    }
}
