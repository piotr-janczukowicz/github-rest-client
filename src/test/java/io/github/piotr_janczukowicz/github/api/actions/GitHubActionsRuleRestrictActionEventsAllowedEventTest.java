package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubActionsRuleRestrictActionEventsAllowedEventTest
        extends AbstractOpenStringEnumTest<GitHubActionsRuleRestrictActionEventsAllowedEvent> {

    GitHubActionsRuleRestrictActionEventsAllowedEventTest() {
        super(
                GitHubActionsRuleRestrictActionEventsAllowedEvent.class,
                GitHubActionsRuleRestrictActionEventsAllowedEvent::of,
                GitHubActionsRuleRestrictActionEventsAllowedEvent::value,
                "unknown-value",
                GitHubActionsRuleRestrictActionEventsAllowedEvent.UNRECOGNIZED);
    }
}
