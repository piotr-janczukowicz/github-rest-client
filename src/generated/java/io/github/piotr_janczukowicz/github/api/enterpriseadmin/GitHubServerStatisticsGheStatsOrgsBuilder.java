package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsOrgsBuilder {

    private Integer totalOrgs;
    private Integer disabledOrgs;
    private Integer totalTeams;
    private Integer totalTeamMembers;

    private GitHubServerStatisticsGheStatsOrgsBuilder() {}

    public static GitHubServerStatisticsGheStatsOrgsBuilder builder() {
        return new GitHubServerStatisticsGheStatsOrgsBuilder();
    }

    public static GitHubServerStatisticsGheStatsOrgsBuilder builder(final GitHubServerStatisticsGheStatsOrgs from) {
        return new GitHubServerStatisticsGheStatsOrgsBuilder()
                .totalOrgs(from.totalOrgs())
                .disabledOrgs(from.disabledOrgs())
                .totalTeams(from.totalTeams())
                .totalTeamMembers(from.totalTeamMembers());
    }

    public GitHubServerStatisticsGheStatsOrgsBuilder totalOrgs(final Integer totalOrgs) {
        this.totalOrgs = totalOrgs;
        return this;
    }

    public GitHubServerStatisticsGheStatsOrgsBuilder disabledOrgs(final Integer disabledOrgs) {
        this.disabledOrgs = disabledOrgs;
        return this;
    }

    public GitHubServerStatisticsGheStatsOrgsBuilder totalTeams(final Integer totalTeams) {
        this.totalTeams = totalTeams;
        return this;
    }

    public GitHubServerStatisticsGheStatsOrgsBuilder totalTeamMembers(final Integer totalTeamMembers) {
        this.totalTeamMembers = totalTeamMembers;
        return this;
    }

    public GitHubServerStatisticsGheStatsOrgs build() {
        return new GitHubServerStatisticsGheStatsOrgs(totalOrgs, disabledOrgs, totalTeams, totalTeamMembers);
    }
}
