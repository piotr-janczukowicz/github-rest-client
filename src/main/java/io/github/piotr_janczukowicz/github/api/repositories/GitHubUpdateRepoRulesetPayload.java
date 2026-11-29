package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditions;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateRepoRulesetPayload(
        @Nullable String name,
        @Nullable GitHubRepositoryRulesetPayloadTarget target,
        @Nullable GitHubRepositoryRuleEnforcement enforcement,
        @Nullable List<GitHubRepositoryRulesetBypassActor> bypassActors,
        @Nullable GitHubRepositoryRulesetConditions conditions,
        @Nullable List<GitHubRepositoryRule> rules) {
    public GitHubUpdateRepoRulesetPayload {
        bypassActors = ListUtils.copy(bypassActors);
        rules = ListUtils.copy(rules);
    }
}
