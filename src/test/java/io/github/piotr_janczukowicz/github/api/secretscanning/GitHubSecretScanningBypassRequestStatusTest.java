package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningBypassRequestStatusTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningBypassRequestStatus> {

    GitHubSecretScanningBypassRequestStatusTest() {
        super(
                GitHubSecretScanningBypassRequestStatus.class,
                GitHubSecretScanningBypassRequestStatus::of,
                GitHubSecretScanningBypassRequestStatus::value,
                "unknown-value",
                GitHubSecretScanningBypassRequestStatus.UNRECOGNIZED);
    }
}
