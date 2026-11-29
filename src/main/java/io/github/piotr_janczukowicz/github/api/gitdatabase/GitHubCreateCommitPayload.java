package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateCommitPayload(
        String message,
        String tree,
        @Nullable List<String> parents,
        @Nullable GitHubCreateCommitAuthor author,
        @Nullable GitHubCreateCommitCommitter committer,
        @Nullable String signature) {
    public GitHubCreateCommitPayload {
        requireNonNull(message, "message");
        requireNonNull(tree, "tree");
        parents = ListUtils.copy(parents);
    }
}
