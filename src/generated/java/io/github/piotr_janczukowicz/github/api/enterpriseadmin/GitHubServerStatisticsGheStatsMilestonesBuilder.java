package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsMilestonesBuilder {

    private Integer totalMilestones;
    private Integer openMilestones;
    private Integer closedMilestones;

    private GitHubServerStatisticsGheStatsMilestonesBuilder() {}

    public static GitHubServerStatisticsGheStatsMilestonesBuilder builder() {
        return new GitHubServerStatisticsGheStatsMilestonesBuilder();
    }

    public static GitHubServerStatisticsGheStatsMilestonesBuilder builder(final GitHubServerStatisticsGheStatsMilestones from) {
        return new GitHubServerStatisticsGheStatsMilestonesBuilder()
                .totalMilestones(from.totalMilestones())
                .openMilestones(from.openMilestones())
                .closedMilestones(from.closedMilestones());
    }

    public GitHubServerStatisticsGheStatsMilestonesBuilder totalMilestones(final Integer totalMilestones) {
        this.totalMilestones = totalMilestones;
        return this;
    }

    public GitHubServerStatisticsGheStatsMilestonesBuilder openMilestones(final Integer openMilestones) {
        this.openMilestones = openMilestones;
        return this;
    }

    public GitHubServerStatisticsGheStatsMilestonesBuilder closedMilestones(final Integer closedMilestones) {
        this.closedMilestones = closedMilestones;
        return this;
    }

    public GitHubServerStatisticsGheStatsMilestones build() {
        return new GitHubServerStatisticsGheStatsMilestones(totalMilestones, openMilestones, closedMilestones);
    }
}
