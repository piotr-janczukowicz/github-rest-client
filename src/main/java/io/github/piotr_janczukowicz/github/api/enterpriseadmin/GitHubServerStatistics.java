package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubServerStatistics(
        @Nullable String serverId,

        @Nullable Instant collectionDate,

        @Nullable String schemaVersion,
        @Nullable String ghesVersion,
        @Nullable String hostName,
        @Nullable GitHubServerStatisticsGithubConnect githubConnect,
        @Nullable GitHubServerStatisticsGheStats gheStats,
        @Nullable GitHubServerStatisticsDormantUsers dormantUsers,
        @Nullable GitHubServerStatisticsActions actionsStats,
        @Nullable GitHubServerStatisticsPackages packagesStats) {}
