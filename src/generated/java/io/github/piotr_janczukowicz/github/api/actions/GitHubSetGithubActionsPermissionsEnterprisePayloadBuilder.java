package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder {

    private GitHubEnabledOrganizations enabledOrganizations;
    private GitHubAllowedActions allowedActions;
    private Boolean shaPinningRequired;

    private GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder() {}

    public static GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder builder() {
        return new GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder();
    }

    public static GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder builder(final GitHubSetGithubActionsPermissionsEnterprisePayload from) {
        return new GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder()
                .enabledOrganizations(from.enabledOrganizations())
                .allowedActions(from.allowedActions())
                .shaPinningRequired(from.shaPinningRequired());
    }

    public GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder enabledOrganizations(final GitHubEnabledOrganizations enabledOrganizations) {
        this.enabledOrganizations = enabledOrganizations;
        return this;
    }

    public GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder allowedActions(final GitHubAllowedActions allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder shaPinningRequired(final Boolean shaPinningRequired) {
        this.shaPinningRequired = shaPinningRequired;
        return this;
    }

    public GitHubSetGithubActionsPermissionsEnterprisePayload build() {
        return new GitHubSetGithubActionsPermissionsEnterprisePayload(enabledOrganizations, allowedActions, shaPinningRequired);
    }
}
