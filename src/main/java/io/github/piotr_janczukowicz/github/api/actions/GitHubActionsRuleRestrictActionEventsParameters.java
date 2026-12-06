package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubActionsRuleRestrictActionEventsParameters(
        List<GitHubActionsRuleRestrictActionEventsAllowedEvent> allowedEvents) {
    public GitHubActionsRuleRestrictActionEventsParameters {
        allowedEvents = ListUtils.copyOf(allowedEvents, "allowedEvents");
    }
}
