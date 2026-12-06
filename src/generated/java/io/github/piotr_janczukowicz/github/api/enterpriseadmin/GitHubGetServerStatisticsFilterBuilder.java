package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetServerStatisticsFilterBuilder {

    private String dateStart;
    private String dateEnd;

    private GitHubGetServerStatisticsFilterBuilder() {}

    public static GitHubGetServerStatisticsFilterBuilder builder() {
        return new GitHubGetServerStatisticsFilterBuilder();
    }

    public static GitHubGetServerStatisticsFilterBuilder builder(final GitHubGetServerStatisticsFilter from) {
        return new GitHubGetServerStatisticsFilterBuilder()
                .dateStart(from.dateStart())
                .dateEnd(from.dateEnd());
    }

    public GitHubGetServerStatisticsFilterBuilder dateStart(final String dateStart) {
        this.dateStart = dateStart;
        return this;
    }

    public GitHubGetServerStatisticsFilterBuilder dateEnd(final String dateEnd) {
        this.dateEnd = dateEnd;
        return this;
    }

    public GitHubGetServerStatisticsFilter build() {
        return new GitHubGetServerStatisticsFilter(dateStart, dateEnd);
    }
}
