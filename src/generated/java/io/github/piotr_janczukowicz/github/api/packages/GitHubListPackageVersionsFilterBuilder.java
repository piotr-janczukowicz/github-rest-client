package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListPackageVersionsFilterBuilder {

    private GitHubPackageVersionState state;

    private GitHubListPackageVersionsFilterBuilder() {}

    public static GitHubListPackageVersionsFilterBuilder builder() {
        return new GitHubListPackageVersionsFilterBuilder();
    }

    public static GitHubListPackageVersionsFilterBuilder builder(final GitHubListPackageVersionsFilter from) {
        return new GitHubListPackageVersionsFilterBuilder()
                .state(from.state());
    }

    public GitHubListPackageVersionsFilterBuilder state(final GitHubPackageVersionState state) {
        this.state = state;
        return this;
    }

    public GitHubListPackageVersionsFilter build() {
        return new GitHubListPackageVersionsFilter(state);
    }
}
