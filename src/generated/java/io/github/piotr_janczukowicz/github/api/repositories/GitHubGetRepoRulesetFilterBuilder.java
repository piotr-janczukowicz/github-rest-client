package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepoRulesetFilterBuilder {

    private Boolean includesParents;

    private GitHubGetRepoRulesetFilterBuilder() {}

    public static GitHubGetRepoRulesetFilterBuilder builder() {
        return new GitHubGetRepoRulesetFilterBuilder();
    }

    public static GitHubGetRepoRulesetFilterBuilder builder(final GitHubGetRepoRulesetFilter from) {
        return new GitHubGetRepoRulesetFilterBuilder()
                .includesParents(from.includesParents());
    }

    public GitHubGetRepoRulesetFilterBuilder includesParents(final Boolean includesParents) {
        this.includesParents = includesParents;
        return this;
    }

    public GitHubGetRepoRulesetFilter build() {
        return new GitHubGetRepoRulesetFilter(includesParents);
    }
}
