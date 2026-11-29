package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitSearchResultItemCommitTree(String sha, String url) {
    public GitHubCommitSearchResultItemCommitTree {
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
    }
}
