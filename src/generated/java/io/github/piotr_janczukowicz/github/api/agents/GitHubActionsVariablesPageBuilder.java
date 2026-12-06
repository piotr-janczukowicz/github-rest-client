package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsVariable;
import java.util.List;

@Generated
public final class GitHubActionsVariablesPageBuilder {

    private int totalCount;
    private List<GitHubActionsVariable> variables;

    private GitHubActionsVariablesPageBuilder() {}

    public static GitHubActionsVariablesPageBuilder builder() {
        return new GitHubActionsVariablesPageBuilder();
    }

    public static GitHubActionsVariablesPageBuilder builder(final GitHubActionsVariablesPage from) {
        return new GitHubActionsVariablesPageBuilder()
                .totalCount(from.totalCount())
                .variables(from.variables());
    }

    public GitHubActionsVariablesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsVariablesPageBuilder variables(final List<GitHubActionsVariable> variables) {
        this.variables = variables;
        return this;
    }

    public GitHubActionsVariablesPage build() {
        return new GitHubActionsVariablesPage(totalCount, variables);
    }
}
