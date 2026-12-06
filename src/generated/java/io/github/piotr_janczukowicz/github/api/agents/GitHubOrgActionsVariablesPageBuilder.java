package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsVariable;
import java.util.List;

@Generated
public final class GitHubOrgActionsVariablesPageBuilder {

    private int totalCount;
    private List<GitHubOrganizationActionsVariable> variables;

    private GitHubOrgActionsVariablesPageBuilder() {}

    public static GitHubOrgActionsVariablesPageBuilder builder() {
        return new GitHubOrgActionsVariablesPageBuilder();
    }

    public static GitHubOrgActionsVariablesPageBuilder builder(final GitHubOrgActionsVariablesPage from) {
        return new GitHubOrgActionsVariablesPageBuilder()
                .totalCount(from.totalCount())
                .variables(from.variables());
    }

    public GitHubOrgActionsVariablesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrgActionsVariablesPageBuilder variables(final List<GitHubOrganizationActionsVariable> variables) {
        this.variables = variables;
        return this;
    }

    public GitHubOrgActionsVariablesPage build() {
        return new GitHubOrgActionsVariablesPage(totalCount, variables);
    }
}
