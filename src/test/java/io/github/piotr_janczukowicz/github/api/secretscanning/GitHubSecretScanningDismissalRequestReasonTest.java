package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningDismissalRequestReasonTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningDismissalRequestReason> {

    GitHubSecretScanningDismissalRequestReasonTest() {
        super(
                GitHubSecretScanningDismissalRequestReason.class,
                GitHubSecretScanningDismissalRequestReason::of,
                GitHubSecretScanningDismissalRequestReason::value,
                "unknown-value",
                GitHubSecretScanningDismissalRequestReason.UNRECOGNIZED);
    }
}
