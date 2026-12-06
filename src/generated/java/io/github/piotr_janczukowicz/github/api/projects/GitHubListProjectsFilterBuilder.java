package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListProjectsFilterBuilder {

    private String q;

    private GitHubListProjectsFilterBuilder() {}

    public static GitHubListProjectsFilterBuilder builder() {
        return new GitHubListProjectsFilterBuilder();
    }

    public static GitHubListProjectsFilterBuilder builder(final GitHubListProjectsFilter from) {
        return new GitHubListProjectsFilterBuilder()
                .q(from.q());
    }

    public GitHubListProjectsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubListProjectsFilter build() {
        return new GitHubListProjectsFilter(q);
    }
}
