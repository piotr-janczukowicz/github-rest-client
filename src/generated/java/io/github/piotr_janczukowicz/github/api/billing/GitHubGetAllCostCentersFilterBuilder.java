package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAllCostCentersFilterBuilder {

    private GitHubGetAllCostCentersState state;

    private GitHubGetAllCostCentersFilterBuilder() {}

    public static GitHubGetAllCostCentersFilterBuilder builder() {
        return new GitHubGetAllCostCentersFilterBuilder();
    }

    public static GitHubGetAllCostCentersFilterBuilder builder(final GitHubGetAllCostCentersFilter from) {
        return new GitHubGetAllCostCentersFilterBuilder()
                .state(from.state());
    }

    public GitHubGetAllCostCentersFilterBuilder state(final GitHubGetAllCostCentersState state) {
        this.state = state;
        return this;
    }

    public GitHubGetAllCostCentersFilter build() {
        return new GitHubGetAllCostCentersFilter(state);
    }
}
