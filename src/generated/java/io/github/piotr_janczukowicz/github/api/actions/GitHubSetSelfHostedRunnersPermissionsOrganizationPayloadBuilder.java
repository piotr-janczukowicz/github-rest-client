package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder {

    private GitHubSelfHostedRunnersEnabledRepositories enabledRepositories;

    private GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder() {}

    public static GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder builder() {
        return new GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder();
    }

    public static GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder builder(final GitHubSetSelfHostedRunnersPermissionsOrganizationPayload from) {
        return new GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder()
                .enabledRepositories(from.enabledRepositories());
    }

    public GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder enabledRepositories(final GitHubSelfHostedRunnersEnabledRepositories enabledRepositories) {
        this.enabledRepositories = enabledRepositories;
        return this;
    }

    public GitHubSetSelfHostedRunnersPermissionsOrganizationPayload build() {
        return new GitHubSetSelfHostedRunnersPermissionsOrganizationPayload(enabledRepositories);
    }
}
