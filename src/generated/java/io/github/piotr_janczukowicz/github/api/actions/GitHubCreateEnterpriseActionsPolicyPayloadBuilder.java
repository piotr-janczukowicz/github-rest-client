package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import java.util.List;

@Generated
public final class GitHubCreateEnterpriseActionsPolicyPayloadBuilder {

    private String name;
    private GitHubRepositoryRuleEnforcement enforcement;
    private GitHubActionsPolicyEnterpriseConditions conditions;
    private List<GitHubActionsRule> rules;

    private GitHubCreateEnterpriseActionsPolicyPayloadBuilder() {}

    public static GitHubCreateEnterpriseActionsPolicyPayloadBuilder builder() {
        return new GitHubCreateEnterpriseActionsPolicyPayloadBuilder();
    }

    public static GitHubCreateEnterpriseActionsPolicyPayloadBuilder builder(final GitHubCreateEnterpriseActionsPolicyPayload from) {
        return new GitHubCreateEnterpriseActionsPolicyPayloadBuilder()
                .name(from.name())
                .enforcement(from.enforcement())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubCreateEnterpriseActionsPolicyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateEnterpriseActionsPolicyPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateEnterpriseActionsPolicyPayloadBuilder conditions(final GitHubActionsPolicyEnterpriseConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubCreateEnterpriseActionsPolicyPayloadBuilder rules(final List<GitHubActionsRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubCreateEnterpriseActionsPolicyPayload build() {
        return new GitHubCreateEnterpriseActionsPolicyPayload(name, enforcement, conditions, rules);
    }
}
