package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningLocationTypeTest extends AbstractOpenStringEnumTest<GitHubSecretScanningLocationType> {

    GitHubSecretScanningLocationTypeTest() {
        super(
                GitHubSecretScanningLocationType.class,
                GitHubSecretScanningLocationType::of,
                GitHubSecretScanningLocationType::value,
                "unknown-value",
                GitHubSecretScanningLocationType.UNRECOGNIZED);
    }
}
