package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseMilestoneOverviewBuilder {

    private int totalMilestones;
    private int openMilestones;
    private int closedMilestones;

    private GitHubEnterpriseMilestoneOverviewBuilder() {}

    public static GitHubEnterpriseMilestoneOverviewBuilder builder() {
        return new GitHubEnterpriseMilestoneOverviewBuilder();
    }

    public static GitHubEnterpriseMilestoneOverviewBuilder builder(final GitHubEnterpriseMilestoneOverview from) {
        return new GitHubEnterpriseMilestoneOverviewBuilder()
                .totalMilestones(from.totalMilestones())
                .openMilestones(from.openMilestones())
                .closedMilestones(from.closedMilestones());
    }

    public GitHubEnterpriseMilestoneOverviewBuilder totalMilestones(final int totalMilestones) {
        this.totalMilestones = totalMilestones;
        return this;
    }

    public GitHubEnterpriseMilestoneOverviewBuilder openMilestones(final int openMilestones) {
        this.openMilestones = openMilestones;
        return this;
    }

    public GitHubEnterpriseMilestoneOverviewBuilder closedMilestones(final int closedMilestones) {
        this.closedMilestones = closedMilestones;
        return this;
    }

    public GitHubEnterpriseMilestoneOverview build() {
        return new GitHubEnterpriseMilestoneOverview(totalMilestones, openMilestones, closedMilestones);
    }
}
