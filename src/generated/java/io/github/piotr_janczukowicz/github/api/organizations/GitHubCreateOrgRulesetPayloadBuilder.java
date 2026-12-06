package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrgRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrgRulesetConditions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetTarget;
import java.util.List;

@Generated
public final class GitHubCreateOrgRulesetPayloadBuilder {

    private String name;
    private GitHubRepositoryRulesetTarget target;
    private GitHubRepositoryRuleEnforcement enforcement;
    private List<GitHubRepositoryRulesetBypassActor> bypassActors;
    private GitHubOrgRulesetConditions conditions;
    private List<GitHubOrgRule> rules;
    private GitHubCreateOrgRulesetSourceType sourceType;

    private GitHubCreateOrgRulesetPayloadBuilder() {}

    public static GitHubCreateOrgRulesetPayloadBuilder builder() {
        return new GitHubCreateOrgRulesetPayloadBuilder();
    }

    public static GitHubCreateOrgRulesetPayloadBuilder builder(final GitHubCreateOrgRulesetPayload from) {
        return new GitHubCreateOrgRulesetPayloadBuilder()
                .name(from.name())
                .target(from.target())
                .enforcement(from.enforcement())
                .bypassActors(from.bypassActors())
                .conditions(from.conditions())
                .rules(from.rules())
                .sourceType(from.sourceType());
    }

    public GitHubCreateOrgRulesetPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateOrgRulesetPayloadBuilder target(final GitHubRepositoryRulesetTarget target) {
        this.target = target;
        return this;
    }

    public GitHubCreateOrgRulesetPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateOrgRulesetPayloadBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActor> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubCreateOrgRulesetPayloadBuilder conditions(final GitHubOrgRulesetConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubCreateOrgRulesetPayloadBuilder rules(final List<GitHubOrgRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubCreateOrgRulesetPayloadBuilder sourceType(final GitHubCreateOrgRulesetSourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubCreateOrgRulesetPayload build() {
        return new GitHubCreateOrgRulesetPayload(name, target, enforcement, bypassActors, conditions, rules, sourceType);
    }
}
