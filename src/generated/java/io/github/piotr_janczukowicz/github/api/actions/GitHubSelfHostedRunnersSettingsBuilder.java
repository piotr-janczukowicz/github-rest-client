package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSelfHostedRunnersSettingsBuilder {

    private GitHubSelfHostedRunnersEnabledRepositories enabledRepositories;
    private String selectedRepositoriesUrl;

    private GitHubSelfHostedRunnersSettingsBuilder() {}

    public static GitHubSelfHostedRunnersSettingsBuilder builder() {
        return new GitHubSelfHostedRunnersSettingsBuilder();
    }

    public static GitHubSelfHostedRunnersSettingsBuilder builder(final GitHubSelfHostedRunnersSettings from) {
        return new GitHubSelfHostedRunnersSettingsBuilder()
                .enabledRepositories(from.enabledRepositories())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl());
    }

    public GitHubSelfHostedRunnersSettingsBuilder enabledRepositories(final GitHubSelfHostedRunnersEnabledRepositories enabledRepositories) {
        this.enabledRepositories = enabledRepositories;
        return this;
    }

    public GitHubSelfHostedRunnersSettingsBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubSelfHostedRunnersSettings build() {
        return new GitHubSelfHostedRunnersSettings(enabledRepositories, selectedRepositoriesUrl);
    }
}
