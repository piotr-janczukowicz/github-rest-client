package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAllowedActionsTest extends AbstractOpenStringEnumTest<GitHubAllowedActions> {

    GitHubAllowedActionsTest() {
        super(
                GitHubAllowedActions.class,
                GitHubAllowedActions::of,
                GitHubAllowedActions::value,
                "unknown-value",
                GitHubAllowedActions.UNRECOGNIZED);
    }
}
