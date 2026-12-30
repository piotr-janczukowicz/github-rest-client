package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubGetBudget(
        String id,
        GitHubGetBudgetBudgetScope budgetScope,
        String budgetEntityName,
        @Nullable String budgetEntityId,
        @Nullable String user,
        int budgetAmount,
        boolean preventFurtherUsage,
        String budgetProductSku,
        GitHubGetBudgetBudgetType budgetType,
        GitHubGetBudgetBudgetAlerting budgetAlerting,
        @Nullable Double consumedAmount,
        @Nullable Map<String, List<String>> budgetThresholds,
        @Nullable Boolean hasNextPage) {
    public GitHubGetBudget {
        requireNonNull(id, "id");
        requireNonNull(budgetScope, "budgetScope");
        requireNonNull(budgetEntityName, "budgetEntityName");
        requireNonNull(budgetProductSku, "budgetProductSku");
        requireNonNull(budgetType, "budgetType");
        requireNonNull(budgetAlerting, "budgetAlerting");
    }
}
