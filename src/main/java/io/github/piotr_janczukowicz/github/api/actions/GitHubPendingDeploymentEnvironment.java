package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPendingDeploymentEnvironment(
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String name,
        @Nullable String url,
        @Nullable String htmlUrl) {}
