package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
public record GitHubServerStatisticsGheStatsComments(
        @Nullable Integer totalCommitComments,
        @Nullable Integer totalGistComments,
        @Nullable Integer totalIssueComments,
        @Nullable Integer totalPullRequestComments) {}
