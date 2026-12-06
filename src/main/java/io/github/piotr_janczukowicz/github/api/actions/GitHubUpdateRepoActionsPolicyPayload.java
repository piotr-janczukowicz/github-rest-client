package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubUpdateRepoActionsPolicyPayload(
        @Nullable String name,
        @Nullable GitHubRepositoryRuleEnforcement enforcement,
        @Nullable GitHubActionsPolicyRepoConditions conditions,
        @Nullable List<GitHubActionsRule> rules) {
    public GitHubUpdateRepoActionsPolicyPayload {
        rules = ListUtils.copy(rules);
    }
}
