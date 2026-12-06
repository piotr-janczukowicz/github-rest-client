package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsRuleRestrictActionEventsBuilder {

    private GitHubActionsRuleRestrictActionEventsType type;
    private GitHubActionsRuleRestrictActionEventsParameters parameters;

    private GitHubActionsRuleRestrictActionEventsBuilder() {}

    public static GitHubActionsRuleRestrictActionEventsBuilder builder() {
        return new GitHubActionsRuleRestrictActionEventsBuilder();
    }

    public static GitHubActionsRuleRestrictActionEventsBuilder builder(final GitHubActionsRuleRestrictActionEvents from) {
        return new GitHubActionsRuleRestrictActionEventsBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubActionsRuleRestrictActionEventsBuilder type(final GitHubActionsRuleRestrictActionEventsType type) {
        this.type = type;
        return this;
    }

    public GitHubActionsRuleRestrictActionEventsBuilder parameters(final GitHubActionsRuleRestrictActionEventsParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubActionsRuleRestrictActionEvents build() {
        return new GitHubActionsRuleRestrictActionEvents(type, parameters);
    }
}
