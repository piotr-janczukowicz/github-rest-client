package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertSeverityTest extends AbstractOpenStringEnumTest<GitHubDependabotAlertSeverity> {

    GitHubDependabotAlertSeverityTest() {
        super(
                GitHubDependabotAlertSeverity.class,
                GitHubDependabotAlertSeverity::of,
                GitHubDependabotAlertSeverity::value,
                "unknown-value",
                GitHubDependabotAlertSeverity.UNRECOGNIZED);
    }
}
