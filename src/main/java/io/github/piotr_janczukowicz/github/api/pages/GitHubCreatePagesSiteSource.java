package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreatePagesSiteSource(
        String branch, @Nullable GitHubPagesSourcePath path) {
    public GitHubCreatePagesSiteSource {
        requireNonNull(branch, "branch");
    }
}
