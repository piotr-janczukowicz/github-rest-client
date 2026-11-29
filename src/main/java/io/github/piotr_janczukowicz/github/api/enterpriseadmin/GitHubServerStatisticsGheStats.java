package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubServerStatisticsGheStats(
        @Nullable GitHubServerStatisticsGheStatsComments comments,
        @Nullable GitHubServerStatisticsGheStatsGists gists,
        @Nullable GitHubServerStatisticsGheStatsHooks hooks,
        @Nullable GitHubServerStatisticsGheStatsIssues issues,
        @Nullable GitHubServerStatisticsGheStatsMilestones milestones,
        @Nullable GitHubServerStatisticsGheStatsOrgs orgs,
        @Nullable GitHubServerStatisticsGheStatsPages pages,
        @Nullable GitHubServerStatisticsGheStatsPulls pulls,
        @Nullable GitHubServerStatisticsGheStatsRepos repos,
        @Nullable GitHubServerStatisticsGheStatsUsers users) {}
