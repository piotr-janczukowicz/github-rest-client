package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubMergedUpstream(
        @Nullable String message,
        @Nullable GitHubMergedUpstreamMergeType mergeType,
        @Nullable String baseBranch) {}
