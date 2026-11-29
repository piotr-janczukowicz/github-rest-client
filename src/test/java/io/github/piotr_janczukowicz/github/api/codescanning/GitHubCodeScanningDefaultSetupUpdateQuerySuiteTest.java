package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupUpdateQuerySuiteTest
        extends AbstractClosedStringEnumTest<GitHubCodeScanningDefaultSetupUpdateQuerySuite> {

    GitHubCodeScanningDefaultSetupUpdateQuerySuiteTest() {
        super(
                GitHubCodeScanningDefaultSetupUpdateQuerySuite.class,
                GitHubCodeScanningDefaultSetupUpdateQuerySuite::of,
                GitHubCodeScanningDefaultSetupUpdateQuerySuite::value,
                "unknown-value");
    }
}
