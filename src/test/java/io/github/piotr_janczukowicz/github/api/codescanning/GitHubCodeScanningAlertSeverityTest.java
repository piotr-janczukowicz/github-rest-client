package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertSeverityTest extends AbstractClosedStringEnumTest<GitHubCodeScanningAlertSeverity> {

    GitHubCodeScanningAlertSeverityTest() {
        super(
                GitHubCodeScanningAlertSeverity.class,
                GitHubCodeScanningAlertSeverity::of,
                GitHubCodeScanningAlertSeverity::value,
                "unknown-value");
    }
}
