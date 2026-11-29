package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSecretScanningAlertUpdateValidityTest
        extends AbstractClosedStringEnumTest<GitHubSecretScanningAlertUpdateValidity> {

    GitHubSecretScanningAlertUpdateValidityTest() {
        super(
                GitHubSecretScanningAlertUpdateValidity.class,
                GitHubSecretScanningAlertUpdateValidity::of,
                GitHubSecretScanningAlertUpdateValidity::value,
                "unknown-value");
    }
}
