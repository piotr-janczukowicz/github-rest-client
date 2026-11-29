package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubBudget(
        String id,
        GitHubBudgetBudgetType budgetType,
        int budgetAmount,
        boolean preventFurtherUsage,
        GitHubBudgetBudgetScope budgetScope,
        @Nullable String budgetEntityName,
        @Nullable String user,
        @Nullable Double consumedAmount,
        String budgetProductSku,
        GitHubBudgetBudgetAlerting budgetAlerting,
        @Nullable LocalDate expiresAt) {
    public GitHubBudget {
        requireNonNull(id, "id");
        requireNonNull(budgetType, "budgetType");
        requireNonNull(budgetScope, "budgetScope");
        requireNonNull(budgetProductSku, "budgetProductSku");
        requireNonNull(budgetAlerting, "budgetAlerting");
    }
}
