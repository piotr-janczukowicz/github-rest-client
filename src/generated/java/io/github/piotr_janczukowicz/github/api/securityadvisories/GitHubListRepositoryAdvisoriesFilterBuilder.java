package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListRepositoryAdvisoriesFilterBuilder {

    private GitHubDirection direction;
    private GitHubRepositoryAdvisoriesSort sort;
    private GitHubRepositoryAdvisoriesFilterState state;

    private GitHubListRepositoryAdvisoriesFilterBuilder() {}

    public static GitHubListRepositoryAdvisoriesFilterBuilder builder() {
        return new GitHubListRepositoryAdvisoriesFilterBuilder();
    }

    public static GitHubListRepositoryAdvisoriesFilterBuilder builder(final GitHubListRepositoryAdvisoriesFilter from) {
        return new GitHubListRepositoryAdvisoriesFilterBuilder()
                .direction(from.direction())
                .sort(from.sort())
                .state(from.state());
    }

    public GitHubListRepositoryAdvisoriesFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListRepositoryAdvisoriesFilterBuilder sort(final GitHubRepositoryAdvisoriesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListRepositoryAdvisoriesFilterBuilder state(final GitHubRepositoryAdvisoriesFilterState state) {
        this.state = state;
        return this;
    }

    public GitHubListRepositoryAdvisoriesFilter build() {
        return new GitHubListRepositoryAdvisoriesFilter(direction, sort, state);
    }
}
