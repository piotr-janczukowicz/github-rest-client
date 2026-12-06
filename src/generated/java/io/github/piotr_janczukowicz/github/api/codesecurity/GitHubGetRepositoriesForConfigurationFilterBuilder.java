package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepositoriesForConfigurationFilterBuilder {

    private String status;

    private GitHubGetRepositoriesForConfigurationFilterBuilder() {}

    public static GitHubGetRepositoriesForConfigurationFilterBuilder builder() {
        return new GitHubGetRepositoriesForConfigurationFilterBuilder();
    }

    public static GitHubGetRepositoriesForConfigurationFilterBuilder builder(final GitHubGetRepositoriesForConfigurationFilter from) {
        return new GitHubGetRepositoriesForConfigurationFilterBuilder()
                .status(from.status());
    }

    public GitHubGetRepositoriesForConfigurationFilterBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubGetRepositoriesForConfigurationFilter build() {
        return new GitHubGetRepositoriesForConfigurationFilter(status);
    }
}
