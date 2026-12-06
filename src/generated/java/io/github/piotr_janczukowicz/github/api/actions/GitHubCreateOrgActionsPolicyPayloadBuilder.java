package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import java.util.List;

@Generated
public final class GitHubCreateOrgActionsPolicyPayloadBuilder {

    private String name;
    private GitHubRepositoryRuleEnforcement enforcement;
    private GitHubActionsPolicyOrgConditions conditions;
    private List<GitHubActionsRule> rules;

    private GitHubCreateOrgActionsPolicyPayloadBuilder() {}

    public static GitHubCreateOrgActionsPolicyPayloadBuilder builder() {
        return new GitHubCreateOrgActionsPolicyPayloadBuilder();
    }

    public static GitHubCreateOrgActionsPolicyPayloadBuilder builder(final GitHubCreateOrgActionsPolicyPayload from) {
        return new GitHubCreateOrgActionsPolicyPayloadBuilder()
                .name(from.name())
                .enforcement(from.enforcement())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubCreateOrgActionsPolicyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateOrgActionsPolicyPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateOrgActionsPolicyPayloadBuilder conditions(final GitHubActionsPolicyOrgConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubCreateOrgActionsPolicyPayloadBuilder rules(final List<GitHubActionsRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubCreateOrgActionsPolicyPayload build() {
        return new GitHubCreateOrgActionsPolicyPayload(name, enforcement, conditions, rules);
    }
}
