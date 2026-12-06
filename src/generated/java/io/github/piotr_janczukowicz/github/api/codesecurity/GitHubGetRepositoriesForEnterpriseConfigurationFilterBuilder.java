package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder {

    private String status;

    private GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder() {}

    public static GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder builder() {
        return new GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder();
    }

    public static GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder builder(final GitHubGetRepositoriesForEnterpriseConfigurationFilter from) {
        return new GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder()
                .status(from.status());
    }

    public GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubGetRepositoriesForEnterpriseConfigurationFilter build() {
        return new GitHubGetRepositoriesForEnterpriseConfigurationFilter(status);
    }
}
