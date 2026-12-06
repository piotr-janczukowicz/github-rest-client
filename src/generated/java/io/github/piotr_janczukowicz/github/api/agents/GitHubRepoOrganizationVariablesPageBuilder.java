package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsVariable;
import java.util.List;

@Generated
public final class GitHubRepoOrganizationVariablesPageBuilder {

    private int totalCount;
    private List<GitHubActionsVariable> variables;

    private GitHubRepoOrganizationVariablesPageBuilder() {}

    public static GitHubRepoOrganizationVariablesPageBuilder builder() {
        return new GitHubRepoOrganizationVariablesPageBuilder();
    }

    public static GitHubRepoOrganizationVariablesPageBuilder builder(final GitHubRepoOrganizationVariablesPage from) {
        return new GitHubRepoOrganizationVariablesPageBuilder()
                .totalCount(from.totalCount())
                .variables(from.variables());
    }

    public GitHubRepoOrganizationVariablesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRepoOrganizationVariablesPageBuilder variables(final List<GitHubActionsVariable> variables) {
        this.variables = variables;
        return this;
    }

    public GitHubRepoOrganizationVariablesPage build() {
        return new GitHubRepoOrganizationVariablesPage(totalCount, variables);
    }
}
