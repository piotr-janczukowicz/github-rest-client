package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsActionsBuilder {

    private Integer numberOfReposUsingActions;
    private String percentageOfReposUsingActions;

    private GitHubServerStatisticsActionsBuilder() {}

    public static GitHubServerStatisticsActionsBuilder builder() {
        return new GitHubServerStatisticsActionsBuilder();
    }

    public static GitHubServerStatisticsActionsBuilder builder(final GitHubServerStatisticsActions from) {
        return new GitHubServerStatisticsActionsBuilder()
                .numberOfReposUsingActions(from.numberOfReposUsingActions())
                .percentageOfReposUsingActions(from.percentageOfReposUsingActions());
    }

    public GitHubServerStatisticsActionsBuilder numberOfReposUsingActions(final Integer numberOfReposUsingActions) {
        this.numberOfReposUsingActions = numberOfReposUsingActions;
        return this;
    }

    public GitHubServerStatisticsActionsBuilder percentageOfReposUsingActions(final String percentageOfReposUsingActions) {
        this.percentageOfReposUsingActions = percentageOfReposUsingActions;
        return this;
    }

    public GitHubServerStatisticsActions build() {
        return new GitHubServerStatisticsActions(numberOfReposUsingActions, percentageOfReposUsingActions);
    }
}
