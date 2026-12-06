package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRulesetConditionsRefNameBuilder {

    private List<String> include;
    private List<String> exclude;

    private GitHubRepositoryRulesetConditionsRefNameBuilder() {}

    public static GitHubRepositoryRulesetConditionsRefNameBuilder builder() {
        return new GitHubRepositoryRulesetConditionsRefNameBuilder();
    }

    public static GitHubRepositoryRulesetConditionsRefNameBuilder builder(final GitHubRepositoryRulesetConditionsRefName from) {
        return new GitHubRepositoryRulesetConditionsRefNameBuilder()
                .include(from.include())
                .exclude(from.exclude());
    }

    public GitHubRepositoryRulesetConditionsRefNameBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRefNameBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRefName build() {
        return new GitHubRepositoryRulesetConditionsRefName(include, exclude);
    }
}
