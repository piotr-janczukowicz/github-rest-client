package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPagesSourceBranchAndPath(String branch, GitHubPagesSourcePath path)
        implements GitHubUpdatePagesSiteSource {
    public GitHubPagesSourceBranchAndPath {
        requireNonNull(branch, "branch");
        requireNonNull(path, "path");
    }
}
