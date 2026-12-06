package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationExternalPropertyInstallationInstallationBuilder {

    private long id;

    private GitHubOrganizationExternalPropertyInstallationInstallationBuilder() {}

    public static GitHubOrganizationExternalPropertyInstallationInstallationBuilder builder() {
        return new GitHubOrganizationExternalPropertyInstallationInstallationBuilder();
    }

    public static GitHubOrganizationExternalPropertyInstallationInstallationBuilder builder(final GitHubOrganizationExternalPropertyInstallationInstallation from) {
        return new GitHubOrganizationExternalPropertyInstallationInstallationBuilder()
                .id(from.id());
    }

    public GitHubOrganizationExternalPropertyInstallationInstallationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrganizationExternalPropertyInstallationInstallation build() {
        return new GitHubOrganizationExternalPropertyInstallationInstallation(id);
    }
}
