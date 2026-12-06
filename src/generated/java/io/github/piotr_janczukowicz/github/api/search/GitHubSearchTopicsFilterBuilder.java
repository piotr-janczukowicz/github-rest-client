package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSearchTopicsFilterBuilder {

    private String q;

    private GitHubSearchTopicsFilterBuilder() {}

    public static GitHubSearchTopicsFilterBuilder builder() {
        return new GitHubSearchTopicsFilterBuilder();
    }

    public static GitHubSearchTopicsFilterBuilder builder(final GitHubSearchTopicsFilter from) {
        return new GitHubSearchTopicsFilterBuilder()
                .q(from.q());
    }

    public GitHubSearchTopicsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubSearchTopicsFilter build() {
        return new GitHubSearchTopicsFilter(q);
    }
}
