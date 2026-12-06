package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import java.util.List;

@Generated
public final class GitHubUpdateRepoActionsPolicyPayloadBuilder {

    private String name;
    private GitHubRepositoryRuleEnforcement enforcement;
    private GitHubActionsPolicyRepoConditions conditions;
    private List<GitHubActionsRule> rules;

    private GitHubUpdateRepoActionsPolicyPayloadBuilder() {}

    public static GitHubUpdateRepoActionsPolicyPayloadBuilder builder() {
        return new GitHubUpdateRepoActionsPolicyPayloadBuilder();
    }

    public static GitHubUpdateRepoActionsPolicyPayloadBuilder builder(final GitHubUpdateRepoActionsPolicyPayload from) {
        return new GitHubUpdateRepoActionsPolicyPayloadBuilder()
                .name(from.name())
                .enforcement(from.enforcement())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubUpdateRepoActionsPolicyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateRepoActionsPolicyPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateRepoActionsPolicyPayloadBuilder conditions(final GitHubActionsPolicyRepoConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubUpdateRepoActionsPolicyPayloadBuilder rules(final List<GitHubActionsRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubUpdateRepoActionsPolicyPayload build() {
        return new GitHubUpdateRepoActionsPolicyPayload(name, enforcement, conditions, rules);
    }
}
