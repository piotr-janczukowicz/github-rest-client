package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsOrganizationPermissionsBuilder {

    private GitHubEnabledRepositories enabledRepositories;
    private String selectedRepositoriesUrl;
    private GitHubAllowedActions allowedActions;
    private String selectedActionsUrl;
    private Boolean shaPinningRequired;

    private GitHubActionsOrganizationPermissionsBuilder() {}

    public static GitHubActionsOrganizationPermissionsBuilder builder() {
        return new GitHubActionsOrganizationPermissionsBuilder();
    }

    public static GitHubActionsOrganizationPermissionsBuilder builder(final GitHubActionsOrganizationPermissions from) {
        return new GitHubActionsOrganizationPermissionsBuilder()
                .enabledRepositories(from.enabledRepositories())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl())
                .allowedActions(from.allowedActions())
                .selectedActionsUrl(from.selectedActionsUrl())
                .shaPinningRequired(from.shaPinningRequired());
    }

    public GitHubActionsOrganizationPermissionsBuilder enabledRepositories(final GitHubEnabledRepositories enabledRepositories) {
        this.enabledRepositories = enabledRepositories;
        return this;
    }

    public GitHubActionsOrganizationPermissionsBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubActionsOrganizationPermissionsBuilder allowedActions(final GitHubAllowedActions allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubActionsOrganizationPermissionsBuilder selectedActionsUrl(final String selectedActionsUrl) {
        this.selectedActionsUrl = selectedActionsUrl;
        return this;
    }

    public GitHubActionsOrganizationPermissionsBuilder shaPinningRequired(final Boolean shaPinningRequired) {
        this.shaPinningRequired = shaPinningRequired;
        return this;
    }

    public GitHubActionsOrganizationPermissions build() {
        return new GitHubActionsOrganizationPermissions(enabledRepositories, selectedRepositoriesUrl, allowedActions, selectedActionsUrl, shaPinningRequired);
    }
}
