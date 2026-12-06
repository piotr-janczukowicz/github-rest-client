package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder {

    private boolean disableSelfHostedRunnersForAllOrgs;

    private GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder() {}

    public static GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder builder() {
        return new GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder();
    }

    public static GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder builder(final GitHubSetSelfHostedRunnersPermissionsEnterprisePayload from) {
        return new GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder()
                .disableSelfHostedRunnersForAllOrgs(from.disableSelfHostedRunnersForAllOrgs());
    }

    public GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder disableSelfHostedRunnersForAllOrgs(final boolean disableSelfHostedRunnersForAllOrgs) {
        this.disableSelfHostedRunnersForAllOrgs = disableSelfHostedRunnersForAllOrgs;
        return this;
    }

    public GitHubSetSelfHostedRunnersPermissionsEnterprisePayload build() {
        return new GitHubSetSelfHostedRunnersPermissionsEnterprisePayload(disableSelfHostedRunnersForAllOrgs);
    }
}
