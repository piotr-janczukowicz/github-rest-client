package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertWithRepositoryReachabilityVerdictTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertWithRepositoryReachabilityVerdict> {

    GitHubDependabotAlertWithRepositoryReachabilityVerdictTest() {
        super(
                GitHubDependabotAlertWithRepositoryReachabilityVerdict.class,
                GitHubDependabotAlertWithRepositoryReachabilityVerdict::of,
                GitHubDependabotAlertWithRepositoryReachabilityVerdict::value,
                "unknown-value",
                GitHubDependabotAlertWithRepositoryReachabilityVerdict.UNRECOGNIZED);
    }
}
