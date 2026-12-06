package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubTimelineCommitTree(String sha, String url) {
    public GitHubTimelineCommitTree {
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
    }
}
