package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubMergePullRequestPayload(
        @Nullable String commitTitle,
        @Nullable String commitMessage,
        @Nullable String sha,
        @Nullable GitHubPullRequestMergeMethod mergeMethod) {}
