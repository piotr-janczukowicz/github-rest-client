package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsVariable;
import java.util.List;

@Generated
public final class GitHubOrganizationActionsVariablesBuilder {

    private int totalCount;
    private List<GitHubOrganizationActionsVariable> variables;

    private GitHubOrganizationActionsVariablesBuilder() {}

    public static GitHubOrganizationActionsVariablesBuilder builder() {
        return new GitHubOrganizationActionsVariablesBuilder();
    }

    public static GitHubOrganizationActionsVariablesBuilder builder(final GitHubOrganizationActionsVariables from) {
        return new GitHubOrganizationActionsVariablesBuilder()
                .totalCount(from.totalCount())
                .variables(from.variables());
    }

    public GitHubOrganizationActionsVariablesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrganizationActionsVariablesBuilder variables(final List<GitHubOrganizationActionsVariable> variables) {
        this.variables = variables;
        return this;
    }

    public GitHubOrganizationActionsVariables build() {
        return new GitHubOrganizationActionsVariables(totalCount, variables);
    }
}
