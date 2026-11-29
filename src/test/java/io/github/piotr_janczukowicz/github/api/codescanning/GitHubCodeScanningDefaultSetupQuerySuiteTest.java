package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupQuerySuiteTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningDefaultSetupQuerySuite> {

    GitHubCodeScanningDefaultSetupQuerySuiteTest() {
        super(
                GitHubCodeScanningDefaultSetupQuerySuite.class,
                GitHubCodeScanningDefaultSetupQuerySuite::of,
                GitHubCodeScanningDefaultSetupQuerySuite::value,
                "unknown-value",
                GitHubCodeScanningDefaultSetupQuerySuite.UNRECOGNIZED);
    }
}
