package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertDismissedReasonTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertDismissedReason> {

    GitHubDependabotAlertDismissedReasonTest() {
        super(
                GitHubDependabotAlertDismissedReason.class,
                GitHubDependabotAlertDismissedReason::of,
                GitHubDependabotAlertDismissedReason::value,
                "unknown-value",
                GitHubDependabotAlertDismissedReason.UNRECOGNIZED);
    }
}
