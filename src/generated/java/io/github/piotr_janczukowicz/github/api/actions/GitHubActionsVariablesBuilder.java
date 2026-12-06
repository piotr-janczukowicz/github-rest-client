package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsVariable;
import java.util.List;

@Generated
public final class GitHubActionsVariablesBuilder {

    private int totalCount;
    private List<GitHubActionsVariable> variables;

    private GitHubActionsVariablesBuilder() {}

    public static GitHubActionsVariablesBuilder builder() {
        return new GitHubActionsVariablesBuilder();
    }

    public static GitHubActionsVariablesBuilder builder(final GitHubActionsVariables from) {
        return new GitHubActionsVariablesBuilder()
                .totalCount(from.totalCount())
                .variables(from.variables());
    }

    public GitHubActionsVariablesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsVariablesBuilder variables(final List<GitHubActionsVariable> variables) {
        this.variables = variables;
        return this;
    }

    public GitHubActionsVariables build() {
        return new GitHubActionsVariables(totalCount, variables);
    }
}
