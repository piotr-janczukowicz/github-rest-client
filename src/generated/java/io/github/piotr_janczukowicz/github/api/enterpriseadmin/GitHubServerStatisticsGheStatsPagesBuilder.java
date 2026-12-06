package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsPagesBuilder {

    private Integer totalPages;

    private GitHubServerStatisticsGheStatsPagesBuilder() {}

    public static GitHubServerStatisticsGheStatsPagesBuilder builder() {
        return new GitHubServerStatisticsGheStatsPagesBuilder();
    }

    public static GitHubServerStatisticsGheStatsPagesBuilder builder(final GitHubServerStatisticsGheStatsPages from) {
        return new GitHubServerStatisticsGheStatsPagesBuilder()
                .totalPages(from.totalPages());
    }

    public GitHubServerStatisticsGheStatsPagesBuilder totalPages(final Integer totalPages) {
        this.totalPages = totalPages;
        return this;
    }

    public GitHubServerStatisticsGheStatsPages build() {
        return new GitHubServerStatisticsGheStatsPages(totalPages);
    }
}
