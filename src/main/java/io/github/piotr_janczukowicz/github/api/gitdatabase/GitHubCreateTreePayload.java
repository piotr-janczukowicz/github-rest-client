package io.github.piotr_janczukowicz.github.api.gitdatabase;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateTreePayload(
        List<GitHubCreateTreeEntry> tree, @Nullable String baseTree) {
    public GitHubCreateTreePayload {
        tree = ListUtils.copyOf(tree, "tree");
    }
}
