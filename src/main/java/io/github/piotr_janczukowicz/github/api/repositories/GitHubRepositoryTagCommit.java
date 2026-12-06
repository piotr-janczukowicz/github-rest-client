package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryTagCommit(String sha, String url) {
    public GitHubRepositoryTagCommit {
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
    }
}
