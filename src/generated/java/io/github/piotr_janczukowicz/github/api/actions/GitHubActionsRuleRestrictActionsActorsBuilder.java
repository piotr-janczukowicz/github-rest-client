package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsRuleRestrictActionsActorsBuilder {

    private GitHubActionsRuleRestrictActionsActorsType type;
    private GitHubActionsRuleRestrictActionsActorsParameters parameters;

    private GitHubActionsRuleRestrictActionsActorsBuilder() {}

    public static GitHubActionsRuleRestrictActionsActorsBuilder builder() {
        return new GitHubActionsRuleRestrictActionsActorsBuilder();
    }

    public static GitHubActionsRuleRestrictActionsActorsBuilder builder(final GitHubActionsRuleRestrictActionsActors from) {
        return new GitHubActionsRuleRestrictActionsActorsBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubActionsRuleRestrictActionsActorsBuilder type(final GitHubActionsRuleRestrictActionsActorsType type) {
        this.type = type;
        return this;
    }

    public GitHubActionsRuleRestrictActionsActorsBuilder parameters(final GitHubActionsRuleRestrictActionsActorsParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubActionsRuleRestrictActionsActors build() {
        return new GitHubActionsRuleRestrictActionsActors(type, parameters);
    }
}
