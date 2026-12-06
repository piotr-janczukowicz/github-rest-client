package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import java.util.List;

@Generated
public final class GitHubSelectedOrganizationsEnabledActionsBuilder {

    private int totalCount;
    private List<GitHubOrganizationSimple> organizations;

    private GitHubSelectedOrganizationsEnabledActionsBuilder() {}

    public static GitHubSelectedOrganizationsEnabledActionsBuilder builder() {
        return new GitHubSelectedOrganizationsEnabledActionsBuilder();
    }

    public static GitHubSelectedOrganizationsEnabledActionsBuilder builder(final GitHubSelectedOrganizationsEnabledActions from) {
        return new GitHubSelectedOrganizationsEnabledActionsBuilder()
                .totalCount(from.totalCount())
                .organizations(from.organizations());
    }

    public GitHubSelectedOrganizationsEnabledActionsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubSelectedOrganizationsEnabledActionsBuilder organizations(final List<GitHubOrganizationSimple> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubSelectedOrganizationsEnabledActions build() {
        return new GitHubSelectedOrganizationsEnabledActions(totalCount, organizations);
    }
}
