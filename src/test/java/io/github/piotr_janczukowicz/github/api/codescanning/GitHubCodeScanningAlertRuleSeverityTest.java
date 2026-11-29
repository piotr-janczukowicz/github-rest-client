package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertRuleSeverityTest extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertRuleSeverity> {

    GitHubCodeScanningAlertRuleSeverityTest() {
        super(
                GitHubCodeScanningAlertRuleSeverity.class,
                GitHubCodeScanningAlertRuleSeverity::of,
                GitHubCodeScanningAlertRuleSeverity::value,
                "unknown-value",
                GitHubCodeScanningAlertRuleSeverity.UNRECOGNIZED);
    }
}
