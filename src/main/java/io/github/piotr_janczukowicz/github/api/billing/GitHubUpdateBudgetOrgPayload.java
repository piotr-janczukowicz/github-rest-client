package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.CLOUD)
@RecordBuilder
public record GitHubUpdateBudgetOrgPayload(
        @Nullable Integer budgetAmount,
        @Nullable Boolean preventFurtherUsage,
        @Nullable GitHubCreateOrganizationBudgetBudgetAlerting budgetAlerting,
        @Nullable OptionalNull<GitHubUpdateBudgetOrgExpiresAt> expiresAt) {}
