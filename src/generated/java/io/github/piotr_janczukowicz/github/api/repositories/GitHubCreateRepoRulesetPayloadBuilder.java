package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditions;
import java.util.List;

@Generated
public final class GitHubCreateRepoRulesetPayloadBuilder {

    private String name;
    private GitHubRepositoryRulesetPayloadTarget target;
    private GitHubRepositoryRuleEnforcement enforcement;
    private List<GitHubRepositoryRulesetBypassActor> bypassActors;
    private GitHubRepositoryRulesetConditions conditions;
    private List<GitHubRepositoryRule> rules;

    private GitHubCreateRepoRulesetPayloadBuilder() {}

    public static GitHubCreateRepoRulesetPayloadBuilder builder() {
        return new GitHubCreateRepoRulesetPayloadBuilder();
    }

    public static GitHubCreateRepoRulesetPayloadBuilder builder(final GitHubCreateRepoRulesetPayload from) {
        return new GitHubCreateRepoRulesetPayloadBuilder()
                .name(from.name())
                .target(from.target())
                .enforcement(from.enforcement())
                .bypassActors(from.bypassActors())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubCreateRepoRulesetPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepoRulesetPayloadBuilder target(final GitHubRepositoryRulesetPayloadTarget target) {
        this.target = target;
        return this;
    }

    public GitHubCreateRepoRulesetPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateRepoRulesetPayloadBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActor> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubCreateRepoRulesetPayloadBuilder conditions(final GitHubRepositoryRulesetConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubCreateRepoRulesetPayloadBuilder rules(final List<GitHubRepositoryRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubCreateRepoRulesetPayload build() {
        return new GitHubCreateRepoRulesetPayload(name, target, enforcement, bypassActors, conditions, rules);
    }
}
