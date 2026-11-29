package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertClassificationTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertClassification> {

    GitHubCodeScanningAlertClassificationTest() {
        super(
                GitHubCodeScanningAlertClassification.class,
                GitHubCodeScanningAlertClassification::of,
                GitHubCodeScanningAlertClassification::value,
                "unknown-value",
                GitHubCodeScanningAlertClassification.UNRECOGNIZED);
    }
}
