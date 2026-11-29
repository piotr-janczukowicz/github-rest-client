package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetAllBudgets(
        List<GitHubBudget> budgets,
        @Nullable String user,
        @Nullable GitHubGetAllBudgetsEffectiveBudget effectiveBudget,
        @Nullable Boolean hasNextPage,
        @Nullable Integer totalCount) {
    public GitHubGetAllBudgets {
        requireNonNull(budgets, "budgets");
    }
}
