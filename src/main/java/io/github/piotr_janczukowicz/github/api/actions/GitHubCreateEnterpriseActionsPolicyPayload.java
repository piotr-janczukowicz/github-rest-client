package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
@RecordBuilder
public record GitHubCreateEnterpriseActionsPolicyPayload(
        String name,
        GitHubRepositoryRuleEnforcement enforcement,
        @Nullable GitHubActionsPolicyEnterpriseConditions conditions,
        @Nullable List<GitHubActionsRule> rules) {
    public GitHubCreateEnterpriseActionsPolicyPayload {
        requireNonNull(name, "name");
        requireNonNull(enforcement, "enforcement");
        rules = ListUtils.copy(rules);
    }
}
