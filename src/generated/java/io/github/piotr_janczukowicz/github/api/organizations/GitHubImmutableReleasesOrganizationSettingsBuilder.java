package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubImmutableReleasesOrganizationSettingsBuilder {

    private GitHubImmutableReleasesEnforcedRepositories enforcedRepositories;
    private String selectedRepositoriesUrl;

    private GitHubImmutableReleasesOrganizationSettingsBuilder() {}

    public static GitHubImmutableReleasesOrganizationSettingsBuilder builder() {
        return new GitHubImmutableReleasesOrganizationSettingsBuilder();
    }

    public static GitHubImmutableReleasesOrganizationSettingsBuilder builder(final GitHubImmutableReleasesOrganizationSettings from) {
        return new GitHubImmutableReleasesOrganizationSettingsBuilder()
                .enforcedRepositories(from.enforcedRepositories())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl());
    }

    public GitHubImmutableReleasesOrganizationSettingsBuilder enforcedRepositories(final GitHubImmutableReleasesEnforcedRepositories enforcedRepositories) {
        this.enforcedRepositories = enforcedRepositories;
        return this;
    }

    public GitHubImmutableReleasesOrganizationSettingsBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubImmutableReleasesOrganizationSettings build() {
        return new GitHubImmutableReleasesOrganizationSettings(enforcedRepositories, selectedRepositoriesUrl);
    }
}
