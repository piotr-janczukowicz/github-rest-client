package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder {

    private String context;
    private Long integrationId;

    private GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder() {}

    public static GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder builder() {
        return new GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder();
    }

    public static GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder builder(final GitHubRepositoryRuleParamsStatusCheckConfiguration from) {
        return new GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder()
                .context(from.context())
                .integrationId(from.integrationId());
    }

    public GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder integrationId(final Long integrationId) {
        this.integrationId = integrationId;
        return this;
    }

    public GitHubRepositoryRuleParamsStatusCheckConfiguration build() {
        return new GitHubRepositoryRuleParamsStatusCheckConfiguration(context, integrationId);
    }
}
