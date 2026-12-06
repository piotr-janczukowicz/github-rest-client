package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubBranchShort(
        String name,
        GitHubBranchShortCommit commit,
        @JsonProperty("protected") boolean isProtected) {
    public GitHubBranchShort {
        requireNonNull(name, "name");
        requireNonNull(commit, "commit");
    }
}
