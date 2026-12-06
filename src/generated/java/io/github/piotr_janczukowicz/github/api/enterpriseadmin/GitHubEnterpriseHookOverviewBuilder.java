package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseHookOverviewBuilder {

    private int totalHooks;
    private int activeHooks;
    private int inactiveHooks;

    private GitHubEnterpriseHookOverviewBuilder() {}

    public static GitHubEnterpriseHookOverviewBuilder builder() {
        return new GitHubEnterpriseHookOverviewBuilder();
    }

    public static GitHubEnterpriseHookOverviewBuilder builder(final GitHubEnterpriseHookOverview from) {
        return new GitHubEnterpriseHookOverviewBuilder()
                .totalHooks(from.totalHooks())
                .activeHooks(from.activeHooks())
                .inactiveHooks(from.inactiveHooks());
    }

    public GitHubEnterpriseHookOverviewBuilder totalHooks(final int totalHooks) {
        this.totalHooks = totalHooks;
        return this;
    }

    public GitHubEnterpriseHookOverviewBuilder activeHooks(final int activeHooks) {
        this.activeHooks = activeHooks;
        return this;
    }

    public GitHubEnterpriseHookOverviewBuilder inactiveHooks(final int inactiveHooks) {
        this.inactiveHooks = inactiveHooks;
        return this;
    }

    public GitHubEnterpriseHookOverview build() {
        return new GitHubEnterpriseHookOverview(totalHooks, activeHooks, inactiveHooks);
    }
}
