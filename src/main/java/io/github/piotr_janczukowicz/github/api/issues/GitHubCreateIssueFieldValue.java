package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateIssueFieldValue(long fieldId, GitHubIssueFieldValue value) {
    public GitHubCreateIssueFieldValue {
        requireNonNull(value, "value");
    }
}
