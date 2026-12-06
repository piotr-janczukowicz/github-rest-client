package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseActionsPolicyPayloadBuilder {

    private String name;
    private GitHubRepositoryRuleEnforcement enforcement;
    private GitHubActionsPolicyEnterpriseConditions conditions;
    private List<GitHubActionsRule> rules;

    private GitHubUpdateEnterpriseActionsPolicyPayloadBuilder() {}

    public static GitHubUpdateEnterpriseActionsPolicyPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseActionsPolicyPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseActionsPolicyPayloadBuilder builder(final GitHubUpdateEnterpriseActionsPolicyPayload from) {
        return new GitHubUpdateEnterpriseActionsPolicyPayloadBuilder()
                .name(from.name())
                .enforcement(from.enforcement())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubUpdateEnterpriseActionsPolicyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateEnterpriseActionsPolicyPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateEnterpriseActionsPolicyPayloadBuilder conditions(final GitHubActionsPolicyEnterpriseConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubUpdateEnterpriseActionsPolicyPayloadBuilder rules(final List<GitHubActionsRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubUpdateEnterpriseActionsPolicyPayload build() {
        return new GitHubUpdateEnterpriseActionsPolicyPayload(name, enforcement, conditions, rules);
    }
}
