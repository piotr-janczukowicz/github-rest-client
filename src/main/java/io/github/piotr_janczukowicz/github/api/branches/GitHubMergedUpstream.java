package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubMergedUpstream(
        @Nullable String message,
        @Nullable GitHubMergedUpstreamMergeType mergeType,
        @Nullable String baseBranch) {}
