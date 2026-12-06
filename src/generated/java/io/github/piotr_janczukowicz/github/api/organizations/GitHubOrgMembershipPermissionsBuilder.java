package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrgMembershipPermissionsBuilder {

    private boolean canCreateRepository;

    private GitHubOrgMembershipPermissionsBuilder() {}

    public static GitHubOrgMembershipPermissionsBuilder builder() {
        return new GitHubOrgMembershipPermissionsBuilder();
    }

    public static GitHubOrgMembershipPermissionsBuilder builder(final GitHubOrgMembershipPermissions from) {
        return new GitHubOrgMembershipPermissionsBuilder()
                .canCreateRepository(from.canCreateRepository());
    }

    public GitHubOrgMembershipPermissionsBuilder canCreateRepository(final boolean canCreateRepository) {
        this.canCreateRepository = canCreateRepository;
        return this;
    }

    public GitHubOrgMembershipPermissions build() {
        return new GitHubOrgMembershipPermissions(canCreateRepository);
    }
}
