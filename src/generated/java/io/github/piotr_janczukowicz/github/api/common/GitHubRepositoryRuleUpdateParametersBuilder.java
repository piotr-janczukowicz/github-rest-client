package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleUpdateParametersBuilder {

    private boolean updateAllowsFetchAndMerge;

    private GitHubRepositoryRuleUpdateParametersBuilder() {}

    public static GitHubRepositoryRuleUpdateParametersBuilder builder() {
        return new GitHubRepositoryRuleUpdateParametersBuilder();
    }

    public static GitHubRepositoryRuleUpdateParametersBuilder builder(final GitHubRepositoryRuleUpdateParameters from) {
        return new GitHubRepositoryRuleUpdateParametersBuilder()
                .updateAllowsFetchAndMerge(from.updateAllowsFetchAndMerge());
    }

    public GitHubRepositoryRuleUpdateParametersBuilder updateAllowsFetchAndMerge(final boolean updateAllowsFetchAndMerge) {
        this.updateAllowsFetchAndMerge = updateAllowsFetchAndMerge;
        return this;
    }

    public GitHubRepositoryRuleUpdateParameters build() {
        return new GitHubRepositoryRuleUpdateParameters(updateAllowsFetchAndMerge);
    }
}
