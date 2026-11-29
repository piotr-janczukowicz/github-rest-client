package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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
public record GitHubCreateRepoRulesetPayload(
        String name,
        @Nullable GitHubRepositoryRulesetPayloadTarget target,
        GitHubRepositoryRuleEnforcement enforcement,
        @Nullable List<GitHubRepositoryRulesetBypassActor> bypassActors,
        @Nullable GitHubRepositoryRulesetConditions conditions,
        @Nullable List<GitHubRepositoryRule> rules) {
    public GitHubCreateRepoRulesetPayload {
        requireNonNull(name, "name");
        requireNonNull(enforcement, "enforcement");
        bypassActors = ListUtils.copy(bypassActors);
        rules = ListUtils.copy(rules);
    }
}
