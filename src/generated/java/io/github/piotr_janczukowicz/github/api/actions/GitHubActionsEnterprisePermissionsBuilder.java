package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsEnterprisePermissionsBuilder {

    private GitHubEnabledOrganizations enabledOrganizations;
    private String selectedOrganizationsUrl;
    private GitHubAllowedActions allowedActions;
    private String selectedActionsUrl;
    private Boolean shaPinningRequired;

    private GitHubActionsEnterprisePermissionsBuilder() {}

    public static GitHubActionsEnterprisePermissionsBuilder builder() {
        return new GitHubActionsEnterprisePermissionsBuilder();
    }

    public static GitHubActionsEnterprisePermissionsBuilder builder(final GitHubActionsEnterprisePermissions from) {
        return new GitHubActionsEnterprisePermissionsBuilder()
                .enabledOrganizations(from.enabledOrganizations())
                .selectedOrganizationsUrl(from.selectedOrganizationsUrl())
                .allowedActions(from.allowedActions())
                .selectedActionsUrl(from.selectedActionsUrl())
                .shaPinningRequired(from.shaPinningRequired());
    }

    public GitHubActionsEnterprisePermissionsBuilder enabledOrganizations(final GitHubEnabledOrganizations enabledOrganizations) {
        this.enabledOrganizations = enabledOrganizations;
        return this;
    }

    public GitHubActionsEnterprisePermissionsBuilder selectedOrganizationsUrl(final String selectedOrganizationsUrl) {
        this.selectedOrganizationsUrl = selectedOrganizationsUrl;
        return this;
    }

    public GitHubActionsEnterprisePermissionsBuilder allowedActions(final GitHubAllowedActions allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubActionsEnterprisePermissionsBuilder selectedActionsUrl(final String selectedActionsUrl) {
        this.selectedActionsUrl = selectedActionsUrl;
        return this;
    }

    public GitHubActionsEnterprisePermissionsBuilder shaPinningRequired(final Boolean shaPinningRequired) {
        this.shaPinningRequired = shaPinningRequired;
        return this;
    }

    public GitHubActionsEnterprisePermissions build() {
        return new GitHubActionsEnterprisePermissions(enabledOrganizations, selectedOrganizationsUrl, allowedActions, selectedActionsUrl, shaPinningRequired);
    }
}
