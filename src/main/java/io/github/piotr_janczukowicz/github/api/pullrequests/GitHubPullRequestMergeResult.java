package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestMergeResult(String sha, boolean merged, String message) {
    public GitHubPullRequestMergeResult {
        requireNonNull(sha, "sha");
        requireNonNull(message, "message");
    }
}
