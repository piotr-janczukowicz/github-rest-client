package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder {

    private List<String> include;
    private List<String> exclude;
    private Boolean isProtected;

    private GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder() {}

    public static GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder builder() {
        return new GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder builder(final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName from) {
        return new GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder()
                .include(from.include())
                .exclude(from.exclude())
                .isProtected(from.isProtected());
    }

    public GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName build() {
        return new GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName(include, exclude, isProtected);
    }
}
