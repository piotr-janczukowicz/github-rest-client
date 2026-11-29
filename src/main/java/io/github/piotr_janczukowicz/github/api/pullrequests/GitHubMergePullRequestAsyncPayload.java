package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubMergePullRequestAsyncPayload(
        @Nullable String commitTitle,
        @Nullable String commitMessage,
        @Nullable String sha,
        @Nullable GitHubPullRequestMergeMethod mergeMethod,
        @Nullable GitHubPullRequestMergeAsyncAction mergeAction,
        @Nullable Boolean bypassRules) {}
