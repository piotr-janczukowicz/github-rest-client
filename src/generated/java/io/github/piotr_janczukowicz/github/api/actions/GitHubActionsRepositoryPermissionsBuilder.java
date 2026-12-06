package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsRepositoryPermissionsBuilder {

    private boolean enabled;
    private GitHubAllowedActions allowedActions;
    private String selectedActionsUrl;
    private Boolean shaPinningRequired;

    private GitHubActionsRepositoryPermissionsBuilder() {}

    public static GitHubActionsRepositoryPermissionsBuilder builder() {
        return new GitHubActionsRepositoryPermissionsBuilder();
    }

    public static GitHubActionsRepositoryPermissionsBuilder builder(final GitHubActionsRepositoryPermissions from) {
        return new GitHubActionsRepositoryPermissionsBuilder()
                .enabled(from.enabled())
                .allowedActions(from.allowedActions())
                .selectedActionsUrl(from.selectedActionsUrl())
                .shaPinningRequired(from.shaPinningRequired());
    }

    public GitHubActionsRepositoryPermissionsBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubActionsRepositoryPermissionsBuilder allowedActions(final GitHubAllowedActions allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubActionsRepositoryPermissionsBuilder selectedActionsUrl(final String selectedActionsUrl) {
        this.selectedActionsUrl = selectedActionsUrl;
        return this;
    }

    public GitHubActionsRepositoryPermissionsBuilder shaPinningRequired(final Boolean shaPinningRequired) {
        this.shaPinningRequired = shaPinningRequired;
        return this;
    }

    public GitHubActionsRepositoryPermissions build() {
        return new GitHubActionsRepositoryPermissions(enabled, allowedActions, selectedActionsUrl, shaPinningRequired);
    }
}
