package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSecretScanningAlertResolutionTest
        extends AbstractClosedStringEnumTest<GitHubSecretScanningAlertResolution> {

    GitHubSecretScanningAlertResolutionTest() {
        super(
                GitHubSecretScanningAlertResolution.class,
                GitHubSecretScanningAlertResolution::of,
                GitHubSecretScanningAlertResolution::value,
                "unknown-value");
    }
}
