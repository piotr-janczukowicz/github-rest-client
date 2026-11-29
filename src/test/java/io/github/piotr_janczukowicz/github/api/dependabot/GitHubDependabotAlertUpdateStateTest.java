package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDependabotAlertUpdateStateTest extends AbstractClosedStringEnumTest<GitHubDependabotAlertUpdateState> {

    GitHubDependabotAlertUpdateStateTest() {
        super(
                GitHubDependabotAlertUpdateState.class,
                GitHubDependabotAlertUpdateState::of,
                GitHubDependabotAlertUpdateState::value,
                "unknown-value");
    }
}
