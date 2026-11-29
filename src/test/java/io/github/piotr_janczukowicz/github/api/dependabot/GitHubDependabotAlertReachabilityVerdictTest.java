package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertReachabilityVerdictTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertReachabilityVerdict> {

    GitHubDependabotAlertReachabilityVerdictTest() {
        super(
                GitHubDependabotAlertReachabilityVerdict.class,
                GitHubDependabotAlertReachabilityVerdict::of,
                GitHubDependabotAlertReachabilityVerdict::value,
                "unknown-value",
                GitHubDependabotAlertReachabilityVerdict.UNRECOGNIZED);
    }
}
