package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDependabotAlertScopeTest extends AbstractClosedStringEnumTest<GitHubDependabotAlertScope> {

    GitHubDependabotAlertScopeTest() {
        super(
                GitHubDependabotAlertScope.class,
                GitHubDependabotAlertScope::of,
                GitHubDependabotAlertScope::value,
                "unknown-value");
    }
}
