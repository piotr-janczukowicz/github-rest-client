package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsRuleRestrictActionsActorsParametersBuilder {

    private List<GitHubActionsRuleParamsActor> allowedActors;

    private GitHubActionsRuleRestrictActionsActorsParametersBuilder() {}

    public static GitHubActionsRuleRestrictActionsActorsParametersBuilder builder() {
        return new GitHubActionsRuleRestrictActionsActorsParametersBuilder();
    }

    public static GitHubActionsRuleRestrictActionsActorsParametersBuilder builder(final GitHubActionsRuleRestrictActionsActorsParameters from) {
        return new GitHubActionsRuleRestrictActionsActorsParametersBuilder()
                .allowedActors(from.allowedActors());
    }

    public GitHubActionsRuleRestrictActionsActorsParametersBuilder allowedActors(final List<GitHubActionsRuleParamsActor> allowedActors) {
        this.allowedActors = allowedActors;
        return this;
    }

    public GitHubActionsRuleRestrictActionsActorsParameters build() {
        return new GitHubActionsRuleRestrictActionsActorsParameters(allowedActors);
    }
}
