package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertDismissedReasonTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertDismissedReason> {

    GitHubCodeScanningAlertDismissedReasonTest() {
        super(
                GitHubCodeScanningAlertDismissedReason.class,
                GitHubCodeScanningAlertDismissedReason::of,
                GitHubCodeScanningAlertDismissedReason::value,
                "unknown-value",
                GitHubCodeScanningAlertDismissedReason.UNRECOGNIZED);
    }
}
