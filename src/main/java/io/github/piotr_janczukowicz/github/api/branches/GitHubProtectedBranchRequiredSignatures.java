package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubProtectedBranchRequiredSignatures(String url, boolean enabled) {
    public GitHubProtectedBranchRequiredSignatures {
        requireNonNull(url, "url");
    }
}
