package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubShortBranch(
        String name,
        GitHubShortBranchCommit commit,
        @JsonProperty("protected") boolean protectedBranch,
        @Nullable GitHubBranchProtection protection,
        @Nullable String protectionUrl) {
    public GitHubShortBranch {
        requireNonNull(name, "name");
        requireNonNull(commit, "commit");
    }
}
