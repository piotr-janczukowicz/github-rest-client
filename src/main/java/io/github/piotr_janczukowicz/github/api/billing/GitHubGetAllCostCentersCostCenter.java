package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubGetAllCostCentersCostCenter(
        String id,
        String name,
        @Nullable GitHubGetAllCostCentersCostCenterState state,
        @Nullable String azureSubscription,
        @Nullable Boolean aiCreditPoolEnabled,
        @Nullable GitHubGetAllCostCentersCostCenterAiCreditPoolState aiCreditPoolState,
        List<GitHubGetAllCostCentersCostCenterResource> resources) {
    public GitHubGetAllCostCentersCostCenter {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
        requireNonNull(resources, "resources");
    }
}
