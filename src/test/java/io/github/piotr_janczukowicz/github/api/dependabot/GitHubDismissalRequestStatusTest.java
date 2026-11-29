package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDismissalRequestStatusTest extends AbstractClosedStringEnumTest<GitHubDismissalRequestStatus> {

    GitHubDismissalRequestStatusTest() {
        super(
                GitHubDismissalRequestStatus.class,
                GitHubDismissalRequestStatus::of,
                GitHubDismissalRequestStatus::value,
                "unknown-value");
    }
}
