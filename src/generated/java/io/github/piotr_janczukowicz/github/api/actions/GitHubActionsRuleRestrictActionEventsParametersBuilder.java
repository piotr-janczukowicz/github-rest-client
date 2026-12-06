package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsRuleRestrictActionEventsParametersBuilder {

    private List<GitHubActionsRuleRestrictActionEventsAllowedEvent> allowedEvents;

    private GitHubActionsRuleRestrictActionEventsParametersBuilder() {}

    public static GitHubActionsRuleRestrictActionEventsParametersBuilder builder() {
        return new GitHubActionsRuleRestrictActionEventsParametersBuilder();
    }

    public static GitHubActionsRuleRestrictActionEventsParametersBuilder builder(final GitHubActionsRuleRestrictActionEventsParameters from) {
        return new GitHubActionsRuleRestrictActionEventsParametersBuilder()
                .allowedEvents(from.allowedEvents());
    }

    public GitHubActionsRuleRestrictActionEventsParametersBuilder allowedEvents(final List<GitHubActionsRuleRestrictActionEventsAllowedEvent> allowedEvents) {
        this.allowedEvents = allowedEvents;
        return this;
    }

    public GitHubActionsRuleRestrictActionEventsParameters build() {
        return new GitHubActionsRuleRestrictActionEventsParameters(allowedEvents);
    }
}
