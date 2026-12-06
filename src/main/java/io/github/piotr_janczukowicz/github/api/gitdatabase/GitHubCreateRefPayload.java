package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateRefPayload(String ref, String sha) {
    public GitHubCreateRefPayload {
        requireNonNull(ref, "ref");
        requireNonNull(sha, "sha");
    }
}
