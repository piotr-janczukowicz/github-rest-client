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
public record GitHubGetCostCenter(
        String id,
        String name,
        @Nullable String azureSubscription,
        @Nullable GitHubGetCostCenterState state,
        List<GitHubGetCostCenterResource> resources,
        @Nullable Boolean hasNextPage,
        @Nullable Boolean aiCreditPoolEnabled,
        @Nullable GitHubGetCostCenterAiCreditPoolState aiCreditPoolState) {
    public GitHubGetCostCenter {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
        requireNonNull(resources, "resources");
    }
}
