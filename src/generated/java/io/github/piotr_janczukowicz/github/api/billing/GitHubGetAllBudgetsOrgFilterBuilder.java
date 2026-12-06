package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAllBudgetsOrgFilterBuilder {

    private GitHubGetAllBudgetsOrgScope scope;
    private String user;

    private GitHubGetAllBudgetsOrgFilterBuilder() {}

    public static GitHubGetAllBudgetsOrgFilterBuilder builder() {
        return new GitHubGetAllBudgetsOrgFilterBuilder();
    }

    public static GitHubGetAllBudgetsOrgFilterBuilder builder(final GitHubGetAllBudgetsOrgFilter from) {
        return new GitHubGetAllBudgetsOrgFilterBuilder()
                .scope(from.scope())
                .user(from.user());
    }

    public GitHubGetAllBudgetsOrgFilterBuilder scope(final GitHubGetAllBudgetsOrgScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubGetAllBudgetsOrgFilterBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetAllBudgetsOrgFilter build() {
        return new GitHubGetAllBudgetsOrgFilter(scope, user);
    }
}
