package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import java.util.List;

@Generated
public final class GitHubCreateRepoActionsPolicyPayloadBuilder {

    private String name;
    private GitHubRepositoryRuleEnforcement enforcement;
    private GitHubActionsPolicyRepoConditions conditions;
    private List<GitHubActionsRule> rules;

    private GitHubCreateRepoActionsPolicyPayloadBuilder() {}

    public static GitHubCreateRepoActionsPolicyPayloadBuilder builder() {
        return new GitHubCreateRepoActionsPolicyPayloadBuilder();
    }

    public static GitHubCreateRepoActionsPolicyPayloadBuilder builder(final GitHubCreateRepoActionsPolicyPayload from) {
        return new GitHubCreateRepoActionsPolicyPayloadBuilder()
                .name(from.name())
                .enforcement(from.enforcement())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubCreateRepoActionsPolicyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepoActionsPolicyPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateRepoActionsPolicyPayloadBuilder conditions(final GitHubActionsPolicyRepoConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubCreateRepoActionsPolicyPayloadBuilder rules(final List<GitHubActionsRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubCreateRepoActionsPolicyPayload build() {
        return new GitHubCreateRepoActionsPolicyPayload(name, enforcement, conditions, rules);
    }
}
