package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder {

    private GitHubEnabledRepositories enabledRepositories;
    private GitHubAllowedActions allowedActions;
    private Boolean shaPinningRequired;

    private GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder() {}

    public static GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder builder() {
        return new GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder();
    }

    public static GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder builder(final GitHubSetGithubActionsPermissionsOrganizationPayload from) {
        return new GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder()
                .enabledRepositories(from.enabledRepositories())
                .allowedActions(from.allowedActions())
                .shaPinningRequired(from.shaPinningRequired());
    }

    public GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder enabledRepositories(final GitHubEnabledRepositories enabledRepositories) {
        this.enabledRepositories = enabledRepositories;
        return this;
    }

    public GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder allowedActions(final GitHubAllowedActions allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder shaPinningRequired(final Boolean shaPinningRequired) {
        this.shaPinningRequired = shaPinningRequired;
        return this;
    }

    public GitHubSetGithubActionsPermissionsOrganizationPayload build() {
        return new GitHubSetGithubActionsPermissionsOrganizationPayload(enabledRepositories, allowedActions, shaPinningRequired);
    }
}
