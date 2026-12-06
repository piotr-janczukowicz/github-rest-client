package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubBranchShortCommit(String sha, String url) {
    public GitHubBranchShortCommit {
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
    }
}
