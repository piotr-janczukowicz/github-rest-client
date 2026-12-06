package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditions;
import java.util.List;

@Generated
public final class GitHubUpdateRepoRulesetPayloadBuilder {

    private String name;
    private GitHubRepositoryRulesetPayloadTarget target;
    private GitHubRepositoryRuleEnforcement enforcement;
    private List<GitHubRepositoryRulesetBypassActor> bypassActors;
    private GitHubRepositoryRulesetConditions conditions;
    private List<GitHubRepositoryRule> rules;

    private GitHubUpdateRepoRulesetPayloadBuilder() {}

    public static GitHubUpdateRepoRulesetPayloadBuilder builder() {
        return new GitHubUpdateRepoRulesetPayloadBuilder();
    }

    public static GitHubUpdateRepoRulesetPayloadBuilder builder(final GitHubUpdateRepoRulesetPayload from) {
        return new GitHubUpdateRepoRulesetPayloadBuilder()
                .name(from.name())
                .target(from.target())
                .enforcement(from.enforcement())
                .bypassActors(from.bypassActors())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubUpdateRepoRulesetPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateRepoRulesetPayloadBuilder target(final GitHubRepositoryRulesetPayloadTarget target) {
        this.target = target;
        return this;
    }

    public GitHubUpdateRepoRulesetPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateRepoRulesetPayloadBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActor> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubUpdateRepoRulesetPayloadBuilder conditions(final GitHubRepositoryRulesetConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubUpdateRepoRulesetPayloadBuilder rules(final List<GitHubRepositoryRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubUpdateRepoRulesetPayload build() {
        return new GitHubUpdateRepoRulesetPayload(name, target, enforcement, bypassActors, conditions, rules);
    }
}
