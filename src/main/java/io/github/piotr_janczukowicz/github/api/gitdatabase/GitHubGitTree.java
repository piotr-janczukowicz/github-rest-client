package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGitTree(String sha, @Nullable String url, boolean truncated, List<GitHubGitTreeEntry> tree) {
    public GitHubGitTree {
        requireNonNull(sha, "sha");
        requireNonNull(tree, "tree");
    }
}
