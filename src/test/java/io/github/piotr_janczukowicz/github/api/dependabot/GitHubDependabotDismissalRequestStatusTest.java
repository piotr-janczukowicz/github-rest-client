package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotDismissalRequestStatusTest
        extends AbstractOpenStringEnumTest<GitHubDependabotDismissalRequestStatus> {

    GitHubDependabotDismissalRequestStatusTest() {
        super(
                GitHubDependabotDismissalRequestStatus.class,
                GitHubDependabotDismissalRequestStatus::of,
                GitHubDependabotDismissalRequestStatus::value,
                "unknown-value",
                GitHubDependabotDismissalRequestStatus.UNRECOGNIZED);
    }
}
