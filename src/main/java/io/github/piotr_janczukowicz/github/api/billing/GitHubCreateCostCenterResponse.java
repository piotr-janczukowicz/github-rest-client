package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
public record GitHubCreateCostCenterResponse(
        @Nullable String id,
        @Nullable String name,
        @Nullable String azureSubscription,
        @Nullable GitHubCreateCostCenterResponseState state,
        @Nullable List<GitHubCreateCostCenterResponseResource> resources,
        @Nullable Boolean aiCreditPoolEnabled,
        @Nullable GitHubCreateCostCenterResponseAiCreditPoolState aiCreditPoolState) {}
