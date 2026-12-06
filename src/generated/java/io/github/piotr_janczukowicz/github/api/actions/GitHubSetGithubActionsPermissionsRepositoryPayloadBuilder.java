package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder {

    private boolean enabled;
    private GitHubAllowedActions allowedActions;
    private Boolean shaPinningRequired;

    private GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder() {}

    public static GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder builder() {
        return new GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder();
    }

    public static GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder builder(final GitHubSetGithubActionsPermissionsRepositoryPayload from) {
        return new GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder()
                .enabled(from.enabled())
                .allowedActions(from.allowedActions())
                .shaPinningRequired(from.shaPinningRequired());
    }

    public GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder allowedActions(final GitHubAllowedActions allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder shaPinningRequired(final Boolean shaPinningRequired) {
        this.shaPinningRequired = shaPinningRequired;
        return this;
    }

    public GitHubSetGithubActionsPermissionsRepositoryPayload build() {
        return new GitHubSetGithubActionsPermissionsRepositoryPayload(enabled, allowedActions, shaPinningRequired);
    }
}
