package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestUpdateState;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdatePullRequestPayload(
        @Nullable String title,
        @Nullable String body,
        @Nullable GitHubPullRequestUpdateState state,
        @Nullable String base,
        @Nullable Boolean maintainerCanModify) {}
