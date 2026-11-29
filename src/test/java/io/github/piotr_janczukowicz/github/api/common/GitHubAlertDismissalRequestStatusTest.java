package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAlertDismissalRequestStatusTest extends AbstractClosedStringEnumTest<GitHubAlertDismissalRequestStatus> {

    GitHubAlertDismissalRequestStatusTest() {
        super(
                GitHubAlertDismissalRequestStatus.class,
                GitHubAlertDismissalRequestStatus::of,
                GitHubAlertDismissalRequestStatus::value,
                "unknown-value");
    }
}
