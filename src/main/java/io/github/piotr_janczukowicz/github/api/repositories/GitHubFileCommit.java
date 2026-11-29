package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubFileCommit(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubFileCommitContent content,
        GitHubFileCommitResult commit) {
    public GitHubFileCommit {
        requireNonNull(commit, "commit");
    }
}
