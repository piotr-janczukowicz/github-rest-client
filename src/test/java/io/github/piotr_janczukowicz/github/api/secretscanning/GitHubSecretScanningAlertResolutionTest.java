package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningAlertResolutionTest extends AbstractOpenStringEnumTest<GitHubSecretScanningAlertResolution> {

    GitHubSecretScanningAlertResolutionTest() {
        super(
                GitHubSecretScanningAlertResolution.class,
                GitHubSecretScanningAlertResolution::of,
                GitHubSecretScanningAlertResolution::value,
                "unknown-value",
                GitHubSecretScanningAlertResolution.UNRECOGNIZED);
    }
}
