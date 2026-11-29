package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertStateTest extends AbstractOpenStringEnumTest<GitHubDependabotAlertState> {

    GitHubDependabotAlertStateTest() {
        super(
                GitHubDependabotAlertState.class,
                GitHubDependabotAlertState::of,
                GitHubDependabotAlertState::value,
                "unknown-value",
                GitHubDependabotAlertState.UNRECOGNIZED);
    }
}
