package io.github.piotr_janczukowicz.github.api.activity;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPushEventCommit(
        @Nullable String sha,
        @Nullable String message,
        @Nullable GitHubPushEventCommitAuthor author,
        @Nullable String url,
        @Nullable Boolean distinct) {}
