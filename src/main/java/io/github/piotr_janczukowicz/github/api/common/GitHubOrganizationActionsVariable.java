package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationActionsVariable(
        String name,
        String value,
        Instant createdAt,
        Instant updatedAt,
        GitHubOrganizationActionsVariableVisibility visibility,
        @Nullable String selectedRepositoriesUrl) {
    public GitHubOrganizationActionsVariable {
        requireNonNull(name, "name");
        requireNonNull(value, "value");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(visibility, "visibility");
    }
}
