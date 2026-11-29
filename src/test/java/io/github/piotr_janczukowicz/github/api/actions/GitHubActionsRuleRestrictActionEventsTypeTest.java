package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubActionsRuleRestrictActionEventsTypeTest
        extends AbstractOpenStringEnumTest<GitHubActionsRuleRestrictActionEventsType> {

    GitHubActionsRuleRestrictActionEventsTypeTest() {
        super(
                GitHubActionsRuleRestrictActionEventsType.class,
                GitHubActionsRuleRestrictActionEventsType::of,
                GitHubActionsRuleRestrictActionEventsType::value,
                "unknown-value",
                GitHubActionsRuleRestrictActionEventsType.UNRECOGNIZED);
    }
}
