package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateInstallationAccessTokenFilterBuilder {

    private String clientId;

    private GitHubCreateInstallationAccessTokenFilterBuilder() {}

    public static GitHubCreateInstallationAccessTokenFilterBuilder builder() {
        return new GitHubCreateInstallationAccessTokenFilterBuilder();
    }

    public static GitHubCreateInstallationAccessTokenFilterBuilder builder(final GitHubCreateInstallationAccessTokenFilter from) {
        return new GitHubCreateInstallationAccessTokenFilterBuilder()
                .clientId(from.clientId());
    }

    public GitHubCreateInstallationAccessTokenFilterBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubCreateInstallationAccessTokenFilter build() {
        return new GitHubCreateInstallationAccessTokenFilter(clientId);
    }
}
