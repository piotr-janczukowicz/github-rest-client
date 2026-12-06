package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAllBudgetsFilterBuilder {

    private GitHubGetAllBudgetsScope scope;
    private String user;

    private GitHubGetAllBudgetsFilterBuilder() {}

    public static GitHubGetAllBudgetsFilterBuilder builder() {
        return new GitHubGetAllBudgetsFilterBuilder();
    }

    public static GitHubGetAllBudgetsFilterBuilder builder(final GitHubGetAllBudgetsFilter from) {
        return new GitHubGetAllBudgetsFilterBuilder()
                .scope(from.scope())
                .user(from.user());
    }

    public GitHubGetAllBudgetsFilterBuilder scope(final GitHubGetAllBudgetsScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubGetAllBudgetsFilterBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetAllBudgetsFilter build() {
        return new GitHubGetAllBudgetsFilter(scope, user);
    }
}
