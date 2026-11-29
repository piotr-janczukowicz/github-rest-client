package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertReachabilityReasonTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertReachabilityReason> {

    GitHubDependabotAlertReachabilityReasonTest() {
        super(
                GitHubDependabotAlertReachabilityReason.class,
                GitHubDependabotAlertReachabilityReason::of,
                GitHubDependabotAlertReachabilityReason::value,
                "unknown-value",
                GitHubDependabotAlertReachabilityReason.UNRECOGNIZED);
    }
}
