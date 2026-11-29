package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.CLOUD)
@RecordBuilder
public record GitHubCreateOrganizationBudgetPayload(
        @Nullable Integer budgetAmount,
        @Nullable Boolean preventFurtherUsage,
        @Nullable GitHubCreateOrganizationBudgetBudgetAlerting budgetAlerting,
        @Nullable GitHubCreateOrganizationBudgetBudgetScope budgetScope,
        @Nullable String budgetEntityName,
        @Nullable GitHubCreateOrganizationBudgetBudgetType budgetType,
        @Nullable String budgetProductSku,
        @Nullable String user,
        @Nullable LocalDate expiresAt) {
    public GitHubCreateOrganizationBudgetPayload {
        if (budgetScope == GitHubCreateOrganizationBudgetBudgetScope.USER && user == null) {
            throw new IllegalArgumentException("user is required when budgetScope is user");
        }
    }
}
