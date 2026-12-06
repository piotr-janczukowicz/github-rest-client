package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubAutoMerge(
        GitHubSimpleUser enabledBy,
        GitHubAutoMergeMethod mergeMethod,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitTitle,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitMessage) {
    public GitHubAutoMerge {
        requireNonNull(enabledBy, "enabledBy");
        requireNonNull(mergeMethod, "mergeMethod");
    }
}
