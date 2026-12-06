package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetOrgActionsPoliciesFilterBuilder {

    private Boolean hasParents;

    private GitHubGetOrgActionsPoliciesFilterBuilder() {}

    public static GitHubGetOrgActionsPoliciesFilterBuilder builder() {
        return new GitHubGetOrgActionsPoliciesFilterBuilder();
    }

    public static GitHubGetOrgActionsPoliciesFilterBuilder builder(final GitHubGetOrgActionsPoliciesFilter from) {
        return new GitHubGetOrgActionsPoliciesFilterBuilder()
                .hasParents(from.hasParents());
    }

    public GitHubGetOrgActionsPoliciesFilterBuilder hasParents(final Boolean hasParents) {
        this.hasParents = hasParents;
        return this;
    }

    public GitHubGetOrgActionsPoliciesFilter build() {
        return new GitHubGetOrgActionsPoliciesFilter(hasParents);
    }
}
