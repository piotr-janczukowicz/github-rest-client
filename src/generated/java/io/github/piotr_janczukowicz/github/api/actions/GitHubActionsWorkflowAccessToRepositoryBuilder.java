package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsWorkflowAccessToRepositoryBuilder {

    private GitHubWorkflowAccessLevel accessLevel;

    private GitHubActionsWorkflowAccessToRepositoryBuilder() {}

    public static GitHubActionsWorkflowAccessToRepositoryBuilder builder() {
        return new GitHubActionsWorkflowAccessToRepositoryBuilder();
    }

    public static GitHubActionsWorkflowAccessToRepositoryBuilder builder(final GitHubActionsWorkflowAccessToRepository from) {
        return new GitHubActionsWorkflowAccessToRepositoryBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitHubActionsWorkflowAccessToRepositoryBuilder accessLevel(final GitHubWorkflowAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitHubActionsWorkflowAccessToRepository build() {
        return new GitHubActionsWorkflowAccessToRepository(accessLevel);
    }
}
