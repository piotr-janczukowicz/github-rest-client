package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertWithRepositoryReachabilityReasonTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertWithRepositoryReachabilityReason> {

    GitHubDependabotAlertWithRepositoryReachabilityReasonTest() {
        super(
                GitHubDependabotAlertWithRepositoryReachabilityReason.class,
                GitHubDependabotAlertWithRepositoryReachabilityReason::of,
                GitHubDependabotAlertWithRepositoryReachabilityReason::value,
                "unknown-value",
                GitHubDependabotAlertWithRepositoryReachabilityReason.UNRECOGNIZED);
    }
}
