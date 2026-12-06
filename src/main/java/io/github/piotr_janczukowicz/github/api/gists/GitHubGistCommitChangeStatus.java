package io.github.piotr_janczukowicz.github.api.gists;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubGistCommitChangeStatus(
        @Nullable Integer total,
        @Nullable Integer additions,
        @Nullable Integer deletions) {}
