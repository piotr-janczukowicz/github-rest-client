package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubBranchShort(
        String name,
        GitHubBranchShortCommit commit,
        @JsonProperty("protected") boolean protectedBranch) {
    public GitHubBranchShort {
        requireNonNull(name, "name");
        requireNonNull(commit, "commit");
    }
}
