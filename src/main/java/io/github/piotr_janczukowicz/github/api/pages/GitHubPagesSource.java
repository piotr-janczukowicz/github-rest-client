package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPagesSource(String branch, String path) {
    public GitHubPagesSource {
        requireNonNull(branch, "branch");
        requireNonNull(path, "path");
    }
}
