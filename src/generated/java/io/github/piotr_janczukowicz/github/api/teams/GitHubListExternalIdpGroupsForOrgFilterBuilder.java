package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListExternalIdpGroupsForOrgFilterBuilder {

    private String displayName;

    private GitHubListExternalIdpGroupsForOrgFilterBuilder() {}

    public static GitHubListExternalIdpGroupsForOrgFilterBuilder builder() {
        return new GitHubListExternalIdpGroupsForOrgFilterBuilder();
    }

    public static GitHubListExternalIdpGroupsForOrgFilterBuilder builder(final GitHubListExternalIdpGroupsForOrgFilter from) {
        return new GitHubListExternalIdpGroupsForOrgFilterBuilder()
                .displayName(from.displayName());
    }

    public GitHubListExternalIdpGroupsForOrgFilterBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubListExternalIdpGroupsForOrgFilter build() {
        return new GitHubListExternalIdpGroupsForOrgFilter(displayName);
    }
}
