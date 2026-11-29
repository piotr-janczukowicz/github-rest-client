package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubUpdateBudgetBudget(
        @Nullable String id,
        @Nullable GitHubBudgetBudgetScope budgetScope,
        @Nullable String budgetEntityName,
        @Nullable String user,
        @Nullable Double consumedAmount,
        @Nullable Integer budgetAmount,
        @Nullable Boolean preventFurtherUsage,
        @Nullable String budgetProductSku,
        @Nullable GitHubBudgetBudgetType budgetType,
        @Nullable GitHubUpdateBudgetBudgetBudgetAlerting budgetAlerting,
        @Nullable LocalDate expiresAt) {
    public GitHubUpdateBudgetBudget {
        requireAtLeast(budgetAmount, 0, "budgetAmount");
    }
}
