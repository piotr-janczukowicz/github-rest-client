package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrgRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrgRulesetConditions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateOrgRulesetPayload(
        @Nullable String name,
        @Nullable GitHubRepositoryRulesetTarget target,
        @Nullable GitHubRepositoryRuleEnforcement enforcement,
        @Nullable List<GitHubRepositoryRulesetBypassActor> bypassActors,
        @Nullable GitHubOrgRulesetConditions conditions,
        @Nullable List<GitHubOrgRule> rules) {
    public GitHubUpdateOrgRulesetPayload {
        bypassActors = ListUtils.copy(bypassActors);
        rules = ListUtils.copy(rules);
    }
}
