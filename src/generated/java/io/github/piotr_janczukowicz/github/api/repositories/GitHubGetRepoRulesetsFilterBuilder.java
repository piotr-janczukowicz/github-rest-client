package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepoRulesetsFilterBuilder {

    private Boolean includesParents;
    private String targets;

    private GitHubGetRepoRulesetsFilterBuilder() {}

    public static GitHubGetRepoRulesetsFilterBuilder builder() {
        return new GitHubGetRepoRulesetsFilterBuilder();
    }

    public static GitHubGetRepoRulesetsFilterBuilder builder(final GitHubGetRepoRulesetsFilter from) {
        return new GitHubGetRepoRulesetsFilterBuilder()
                .includesParents(from.includesParents())
                .targets(from.targets());
    }

    public GitHubGetRepoRulesetsFilterBuilder includesParents(final Boolean includesParents) {
        this.includesParents = includesParents;
        return this;
    }

    public GitHubGetRepoRulesetsFilterBuilder targets(final String targets) {
        this.targets = targets;
        return this;
    }

    public GitHubGetRepoRulesetsFilter build() {
        return new GitHubGetRepoRulesetsFilter(includesParents, targets);
    }
}
