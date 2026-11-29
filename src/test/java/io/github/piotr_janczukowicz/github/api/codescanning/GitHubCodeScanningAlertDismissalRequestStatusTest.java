package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertDismissalRequestStatusTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertDismissalRequestStatus> {

    GitHubCodeScanningAlertDismissalRequestStatusTest() {
        super(
                GitHubCodeScanningAlertDismissalRequestStatus.class,
                GitHubCodeScanningAlertDismissalRequestStatus::of,
                GitHubCodeScanningAlertDismissalRequestStatus::value,
                "unknown-value",
                GitHubCodeScanningAlertDismissalRequestStatus.UNRECOGNIZED);
    }
}
