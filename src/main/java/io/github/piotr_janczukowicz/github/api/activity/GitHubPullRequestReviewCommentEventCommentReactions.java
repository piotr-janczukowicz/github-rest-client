package io.github.piotr_janczukowicz.github.api.activity;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestReviewCommentEventCommentReactions(
        @JsonProperty("+1") @Nullable Integer plusOne,
        @JsonProperty("-1") @Nullable Integer minusOne,
        @Nullable Integer confused,
        @Nullable Integer eyes,
        @Nullable Integer heart,
        @Nullable Integer hooray,
        @Nullable Integer laugh,
        @Nullable Integer rocket,
        @Nullable Integer totalCount,
        @Nullable String url) {}
