package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertDependencyScopeTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertDependencyScope> {

    GitHubDependabotAlertDependencyScopeTest() {
        super(
                GitHubDependabotAlertDependencyScope.class,
                GitHubDependabotAlertDependencyScope::of,
                GitHubDependabotAlertDependencyScope::value,
                "unknown-value",
                GitHubDependabotAlertDependencyScope.UNRECOGNIZED);
    }
}
