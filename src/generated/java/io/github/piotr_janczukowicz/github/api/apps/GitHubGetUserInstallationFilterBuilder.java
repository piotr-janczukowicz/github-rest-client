package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetUserInstallationFilterBuilder {

    private String clientId;

    private GitHubGetUserInstallationFilterBuilder() {}

    public static GitHubGetUserInstallationFilterBuilder builder() {
        return new GitHubGetUserInstallationFilterBuilder();
    }

    public static GitHubGetUserInstallationFilterBuilder builder(final GitHubGetUserInstallationFilter from) {
        return new GitHubGetUserInstallationFilterBuilder()
                .clientId(from.clientId());
    }

    public GitHubGetUserInstallationFilterBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubGetUserInstallationFilter build() {
        return new GitHubGetUserInstallationFilter(clientId);
    }
}
