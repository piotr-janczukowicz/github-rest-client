package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepoInstallationFilterBuilder {

    private String clientId;

    private GitHubGetRepoInstallationFilterBuilder() {}

    public static GitHubGetRepoInstallationFilterBuilder builder() {
        return new GitHubGetRepoInstallationFilterBuilder();
    }

    public static GitHubGetRepoInstallationFilterBuilder builder(final GitHubGetRepoInstallationFilter from) {
        return new GitHubGetRepoInstallationFilterBuilder()
                .clientId(from.clientId());
    }

    public GitHubGetRepoInstallationFilterBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubGetRepoInstallationFilter build() {
        return new GitHubGetRepoInstallationFilter(clientId);
    }
}
