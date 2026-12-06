package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder {

    private List<GitHubRepositoryRulesetConditionsRepositoryPropertySpec> include;
    private List<GitHubRepositoryRulesetConditionsRepositoryPropertySpec> exclude;

    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder() {}

    public static GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder builder() {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder builder(final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty from) {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder()
                .include(from.include())
                .exclude(from.exclude());
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder include(final List<GitHubRepositoryRulesetConditionsRepositoryPropertySpec> include) {
        this.include = include;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder exclude(final List<GitHubRepositoryRulesetConditionsRepositoryPropertySpec> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty build() {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty(include, exclude);
    }
}
