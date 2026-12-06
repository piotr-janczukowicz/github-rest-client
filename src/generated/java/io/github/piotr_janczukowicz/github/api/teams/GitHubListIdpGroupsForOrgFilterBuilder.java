package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListIdpGroupsForOrgFilterBuilder {

    private String q;

    private GitHubListIdpGroupsForOrgFilterBuilder() {}

    public static GitHubListIdpGroupsForOrgFilterBuilder builder() {
        return new GitHubListIdpGroupsForOrgFilterBuilder();
    }

    public static GitHubListIdpGroupsForOrgFilterBuilder builder(final GitHubListIdpGroupsForOrgFilter from) {
        return new GitHubListIdpGroupsForOrgFilterBuilder()
                .q(from.q());
    }

    public GitHubListIdpGroupsForOrgFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubListIdpGroupsForOrgFilter build() {
        return new GitHubListIdpGroupsForOrgFilter(q);
    }
}
