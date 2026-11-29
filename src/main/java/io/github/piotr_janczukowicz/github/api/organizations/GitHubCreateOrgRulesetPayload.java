package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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
public record GitHubCreateOrgRulesetPayload(
        String name,
        @Nullable GitHubRepositoryRulesetTarget target,
        GitHubRepositoryRuleEnforcement enforcement,
        @Nullable List<GitHubRepositoryRulesetBypassActor> bypassActors,
        @Nullable GitHubOrgRulesetConditions conditions,
        @Nullable List<GitHubOrgRule> rules,
        @Nullable GitHubCreateOrgRulesetSourceType sourceType) {
    public GitHubCreateOrgRulesetPayload {
        requireNonNull(name, "name");
        requireNonNull(enforcement, "enforcement");
        bypassActors = ListUtils.copy(bypassActors);
        rules = ListUtils.copy(rules);
    }
}
