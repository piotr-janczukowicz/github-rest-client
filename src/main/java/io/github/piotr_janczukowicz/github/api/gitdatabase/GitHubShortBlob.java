package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubShortBlob(String url, String sha) {
    public GitHubShortBlob {
        requireNonNull(url, "url");
        requireNonNull(sha, "sha");
    }
}
