package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubMergeUpstreamPayload(String branch) {
    public GitHubMergeUpstreamPayload {
        requireNonNull(branch, "branch");
    }
}
