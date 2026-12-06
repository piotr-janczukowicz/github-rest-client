package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import java.util.List;

@Generated
public final class GitHubUpdateOrgActionsPolicyPayloadBuilder {

    private String name;
    private GitHubRepositoryRuleEnforcement enforcement;
    private GitHubActionsPolicyOrgConditions conditions;
    private List<GitHubActionsRule> rules;

    private GitHubUpdateOrgActionsPolicyPayloadBuilder() {}

    public static GitHubUpdateOrgActionsPolicyPayloadBuilder builder() {
        return new GitHubUpdateOrgActionsPolicyPayloadBuilder();
    }

    public static GitHubUpdateOrgActionsPolicyPayloadBuilder builder(final GitHubUpdateOrgActionsPolicyPayload from) {
        return new GitHubUpdateOrgActionsPolicyPayloadBuilder()
                .name(from.name())
                .enforcement(from.enforcement())
                .conditions(from.conditions())
                .rules(from.rules());
    }

    public GitHubUpdateOrgActionsPolicyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateOrgActionsPolicyPayloadBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateOrgActionsPolicyPayloadBuilder conditions(final GitHubActionsPolicyOrgConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubUpdateOrgActionsPolicyPayloadBuilder rules(final List<GitHubActionsRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubUpdateOrgActionsPolicyPayload build() {
        return new GitHubUpdateOrgActionsPolicyPayload(name, enforcement, conditions, rules);
    }
}
