package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import java.util.List;

@Generated
public final class GitHubCreateEnterpriseRulesetPayloadBuilder {

    private String name;
    private GitHubCreateEnterpriseRulesetTarget target;
    private GitHubRepositoryRuleEnforcement enforcement;
    private List<GitHubRepositoryRulesetBypassActor> bypassActors;
    private GitHubEnterpriseRulesetConditions conditions;
    private List<GitHubRepositoryRule> rules;

    private GitHubCreateEnterpriseRulesetPayloadBuilder() {}

    public static GitHubCreateEnterpriseRulesetPayloadBuilder builder() {
        return new GitHubCreateEnterpriseRulesetPayloadBuilder();
    }

    public static GitHubCreateEnterpriseRulesetPayloadBuilder builder(final GitHubCreateEnterpriseRulesetPayload from) {
        return new GitHubCreateEnterpriseRulesetPayloadBuilder()
                .name(from.name())
                .target(from.target())
                .enforcement(from.enforcement())
                .bypassActors(from.bypassActors())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubCreateEnterpriseRulesetPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateEnterpriseRulesetPayloadBuilder target(final GitHubCreateEnterpriseRulesetTarget target) {
        this.target = target;
        return this;
    }

    public GitHubCreateEnterpriseRulesetPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateEnterpriseRulesetPayloadBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActor> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubCreateEnterpriseRulesetPayloadBuilder conditions(final GitHubEnterpriseRulesetConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubCreateEnterpriseRulesetPayloadBuilder rules(final List<GitHubRepositoryRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubCreateEnterpriseRulesetPayload build() {
        return new GitHubCreateEnterpriseRulesetPayload(name, target, enforcement, bypassActors, conditions, rules);
    }
}
