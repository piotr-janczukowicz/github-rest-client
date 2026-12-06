package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder {

    private boolean disableSelfHostedRunnersForAllOrgs;

    private GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder() {}

    public static GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder builder() {
        return new GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder();
    }

    public static GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder builder(final GitHubSelfHostedRunnersPermissionsForEnterprise from) {
        return new GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder()
                .disableSelfHostedRunnersForAllOrgs(from.disableSelfHostedRunnersForAllOrgs());
    }

    public GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder disableSelfHostedRunnersForAllOrgs(final boolean disableSelfHostedRunnersForAllOrgs) {
        this.disableSelfHostedRunnersForAllOrgs = disableSelfHostedRunnersForAllOrgs;
        return this;
    }

    public GitHubSelfHostedRunnersPermissionsForEnterprise build() {
        return new GitHubSelfHostedRunnersPermissionsForEnterprise(disableSelfHostedRunnersForAllOrgs);
    }
}
