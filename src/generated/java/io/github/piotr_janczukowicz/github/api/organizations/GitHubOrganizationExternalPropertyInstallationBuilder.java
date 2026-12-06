package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationExternalPropertyInstallationBuilder {

    private String displayName;
    private GitHubOrganizationExternalPropertyInstallationInstallation installation;

    private GitHubOrganizationExternalPropertyInstallationBuilder() {}

    public static GitHubOrganizationExternalPropertyInstallationBuilder builder() {
        return new GitHubOrganizationExternalPropertyInstallationBuilder();
    }

    public static GitHubOrganizationExternalPropertyInstallationBuilder builder(final GitHubOrganizationExternalPropertyInstallation from) {
        return new GitHubOrganizationExternalPropertyInstallationBuilder()
                .displayName(from.displayName())
                .installation(from.installation());
    }

    public GitHubOrganizationExternalPropertyInstallationBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubOrganizationExternalPropertyInstallationBuilder installation(final GitHubOrganizationExternalPropertyInstallationInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubOrganizationExternalPropertyInstallation build() {
        return new GitHubOrganizationExternalPropertyInstallation(displayName, installation);
    }
}
