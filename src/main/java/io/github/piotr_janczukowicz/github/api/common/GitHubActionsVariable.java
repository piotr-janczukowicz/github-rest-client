package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubActionsVariable(String name, String value, Instant createdAt, Instant updatedAt) {
    public GitHubActionsVariable {
        requireNonNull(name, "name");
        requireNonNull(value, "value");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
