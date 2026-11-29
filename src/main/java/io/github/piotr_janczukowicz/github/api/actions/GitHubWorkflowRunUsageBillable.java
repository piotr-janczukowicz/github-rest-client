package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubWorkflowRunUsageBillable(
        @JsonProperty("UBUNTU") @Nullable GitHubWorkflowRunUsageBillableOs ubuntu,
        @JsonProperty("MACOS") @Nullable GitHubWorkflowRunUsageBillableOs macos,
        @JsonProperty("WINDOWS") @Nullable GitHubWorkflowRunUsageBillableOs windows) {}
