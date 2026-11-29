package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningDismissalRequestStatusTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningDismissalRequestStatus> {

    GitHubSecretScanningDismissalRequestStatusTest() {
        super(
                GitHubSecretScanningDismissalRequestStatus.class,
                GitHubSecretScanningDismissalRequestStatus::of,
                GitHubSecretScanningDismissalRequestStatus::value,
                "unknown-value",
                GitHubSecretScanningDismissalRequestStatus.UNRECOGNIZED);
    }
}
