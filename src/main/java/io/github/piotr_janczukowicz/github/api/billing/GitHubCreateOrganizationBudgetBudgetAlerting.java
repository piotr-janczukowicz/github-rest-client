package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.CLOUD)
@RecordBuilder
public record GitHubCreateOrganizationBudgetBudgetAlerting(
        @Nullable Boolean willAlert, @Nullable List<String> alertRecipients) {
    public GitHubCreateOrganizationBudgetBudgetAlerting {
        alertRecipients = ListUtils.copy(alertRecipients);
    }
}
