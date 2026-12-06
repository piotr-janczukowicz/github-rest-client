package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrgRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrgRulesetConditions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetTarget;
import java.util.List;

@Generated
public final class GitHubUpdateOrgRulesetPayloadBuilder {

    private String name;
    private GitHubRepositoryRulesetTarget target;
    private GitHubRepositoryRuleEnforcement enforcement;
    private List<GitHubRepositoryRulesetBypassActor> bypassActors;
    private GitHubOrgRulesetConditions conditions;
    private List<GitHubOrgRule> rules;

    private GitHubUpdateOrgRulesetPayloadBuilder() {}

    public static GitHubUpdateOrgRulesetPayloadBuilder builder() {
        return new GitHubUpdateOrgRulesetPayloadBuilder();
    }

    public static GitHubUpdateOrgRulesetPayloadBuilder builder(final GitHubUpdateOrgRulesetPayload from) {
        return new GitHubUpdateOrgRulesetPayloadBuilder()
                .name(from.name())
                .target(from.target())
                .enforcement(from.enforcement())
                .bypassActors(from.bypassActors())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubUpdateOrgRulesetPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateOrgRulesetPayloadBuilder target(final GitHubRepositoryRulesetTarget target) {
        this.target = target;
        return this;
    }

    public GitHubUpdateOrgRulesetPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateOrgRulesetPayloadBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActor> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubUpdateOrgRulesetPayloadBuilder conditions(final GitHubOrgRulesetConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubUpdateOrgRulesetPayloadBuilder rules(final List<GitHubOrgRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubUpdateOrgRulesetPayload build() {
        return new GitHubUpdateOrgRulesetPayload(name, target, enforcement, bypassActors, conditions, rules);
    }
}
