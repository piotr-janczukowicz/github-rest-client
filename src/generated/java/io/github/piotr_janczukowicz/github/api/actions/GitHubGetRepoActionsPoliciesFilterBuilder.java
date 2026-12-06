package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepoActionsPoliciesFilterBuilder {

    private Boolean hasParents;

    private GitHubGetRepoActionsPoliciesFilterBuilder() {}

    public static GitHubGetRepoActionsPoliciesFilterBuilder builder() {
        return new GitHubGetRepoActionsPoliciesFilterBuilder();
    }

    public static GitHubGetRepoActionsPoliciesFilterBuilder builder(final GitHubGetRepoActionsPoliciesFilter from) {
        return new GitHubGetRepoActionsPoliciesFilterBuilder()
                .hasParents(from.hasParents());
    }

    public GitHubGetRepoActionsPoliciesFilterBuilder hasParents(final Boolean hasParents) {
        this.hasParents = hasParents;
        return this;
    }

    public GitHubGetRepoActionsPoliciesFilter build() {
        return new GitHubGetRepoActionsPoliciesFilter(hasParents);
    }
}
