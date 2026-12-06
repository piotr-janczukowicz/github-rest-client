package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleRequiredStatusChecksParametersBuilder {

    private Boolean doNotEnforceOnCreate;
    private List<GitHubRepositoryRuleParamsStatusCheckConfiguration> requiredStatusChecks;
    private boolean strictRequiredStatusChecksPolicy;

    private GitHubRepositoryRuleRequiredStatusChecksParametersBuilder() {}

    public static GitHubRepositoryRuleRequiredStatusChecksParametersBuilder builder() {
        return new GitHubRepositoryRuleRequiredStatusChecksParametersBuilder();
    }

    public static GitHubRepositoryRuleRequiredStatusChecksParametersBuilder builder(final GitHubRepositoryRuleRequiredStatusChecksParameters from) {
        return new GitHubRepositoryRuleRequiredStatusChecksParametersBuilder()
                .doNotEnforceOnCreate(from.doNotEnforceOnCreate())
                .requiredStatusChecks(from.requiredStatusChecks())
                .strictRequiredStatusChecksPolicy(from.strictRequiredStatusChecksPolicy());
    }

    public GitHubRepositoryRuleRequiredStatusChecksParametersBuilder doNotEnforceOnCreate(final Boolean doNotEnforceOnCreate) {
        this.doNotEnforceOnCreate = doNotEnforceOnCreate;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksParametersBuilder requiredStatusChecks(final List<GitHubRepositoryRuleParamsStatusCheckConfiguration> requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksParametersBuilder strictRequiredStatusChecksPolicy(final boolean strictRequiredStatusChecksPolicy) {
        this.strictRequiredStatusChecksPolicy = strictRequiredStatusChecksPolicy;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksParameters build() {
        return new GitHubRepositoryRuleRequiredStatusChecksParameters(doNotEnforceOnCreate, requiredStatusChecks, strictRequiredStatusChecksPolicy);
    }
}
