package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseRulesetPayloadBuilder {

    private String name;
    private GitHubUpdateEnterpriseRulesetTarget target;
    private GitHubRepositoryRuleEnforcement enforcement;
    private List<GitHubRepositoryRulesetBypassActor> bypassActors;
    private GitHubEnterpriseRulesetConditions conditions;
    private List<GitHubRepositoryRule> rules;

    private GitHubUpdateEnterpriseRulesetPayloadBuilder() {}

    public static GitHubUpdateEnterpriseRulesetPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseRulesetPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseRulesetPayloadBuilder builder(final GitHubUpdateEnterpriseRulesetPayload from) {
        return new GitHubUpdateEnterpriseRulesetPayloadBuilder()
                .name(from.name())
                .target(from.target())
                .enforcement(from.enforcement())
                .bypassActors(from.bypassActors())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubUpdateEnterpriseRulesetPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateEnterpriseRulesetPayloadBuilder target(final GitHubUpdateEnterpriseRulesetTarget target) {
        this.target = target;
        return this;
    }

    public GitHubUpdateEnterpriseRulesetPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateEnterpriseRulesetPayloadBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActor> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubUpdateEnterpriseRulesetPayloadBuilder conditions(final GitHubEnterpriseRulesetConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubUpdateEnterpriseRulesetPayloadBuilder rules(final List<GitHubRepositoryRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubUpdateEnterpriseRulesetPayload build() {
        return new GitHubUpdateEnterpriseRulesetPayload(name, target, enforcement, bypassActors, conditions, rules);
    }
}
