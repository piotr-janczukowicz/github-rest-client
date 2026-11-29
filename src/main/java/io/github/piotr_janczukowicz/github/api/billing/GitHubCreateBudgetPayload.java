package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCreateBudgetPayload(
        int budgetAmount,
        boolean preventFurtherUsage,
        GitHubCreateBudgetPayloadBudgetAlerting budgetAlerting,
        GitHubCreateBudgetPayloadBudgetScope budgetScope,
        @Nullable String budgetEntityName,
        GitHubCreateBudgetPayloadBudgetType budgetType,
        @Nullable String budgetProductSku,
        @Nullable String user,
        @Nullable LocalDate expiresAt) {
    public GitHubCreateBudgetPayload {
        requireNonNull(budgetAlerting, "budgetAlerting");
        requireNonNull(budgetScope, "budgetScope");
        requireNonNull(budgetType, "budgetType");
        if (budgetScope == GitHubCreateBudgetPayloadBudgetScope.USER && user == null) {
            throw new IllegalArgumentException("user is required when budgetScope is user");
        }
    }
}
