package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertDismissalRequestStatusTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertDismissalRequestStatus> {

    GitHubDependabotAlertDismissalRequestStatusTest() {
        super(
                GitHubDependabotAlertDismissalRequestStatus.class,
                GitHubDependabotAlertDismissalRequestStatus::of,
                GitHubDependabotAlertDismissalRequestStatus::value,
                "unknown-value",
                GitHubDependabotAlertDismissalRequestStatus.UNRECOGNIZED);
    }
}
