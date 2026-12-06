package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCodeownersErrors(List<GitHubCodeownersError> errors) {
    public GitHubCodeownersErrors {
        requireNonNull(errors, "errors");
    }
}
