package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetOrgInstallationFilterBuilder {

    private String clientId;

    private GitHubGetOrgInstallationFilterBuilder() {}

    public static GitHubGetOrgInstallationFilterBuilder builder() {
        return new GitHubGetOrgInstallationFilterBuilder();
    }

    public static GitHubGetOrgInstallationFilterBuilder builder(final GitHubGetOrgInstallationFilter from) {
        return new GitHubGetOrgInstallationFilterBuilder()
                .clientId(from.clientId());
    }

    public GitHubGetOrgInstallationFilterBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubGetOrgInstallationFilter build() {
        return new GitHubGetOrgInstallationFilter(clientId);
    }
}
