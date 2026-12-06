package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetConditionsBuilder {

    private GitHubRepositoryRulesetConditionsRefName refName;

    private GitHubRepositoryRulesetConditionsBuilder() {}

    public static GitHubRepositoryRulesetConditionsBuilder builder() {
        return new GitHubRepositoryRulesetConditionsBuilder();
    }

    public static GitHubRepositoryRulesetConditionsBuilder builder(final GitHubRepositoryRulesetConditions from) {
        return new GitHubRepositoryRulesetConditionsBuilder()
                .refName(from.refName());
    }

    public GitHubRepositoryRulesetConditionsBuilder refName(final GitHubRepositoryRulesetConditionsRefName refName) {
        this.refName = refName;
        return this;
    }

    public GitHubRepositoryRulesetConditions build() {
        return new GitHubRepositoryRulesetConditions(refName);
    }
}
