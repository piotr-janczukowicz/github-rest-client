package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertRuleSummarySeverityTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertRuleSummarySeverity> {

    GitHubCodeScanningAlertRuleSummarySeverityTest() {
        super(
                GitHubCodeScanningAlertRuleSummarySeverity.class,
                GitHubCodeScanningAlertRuleSummarySeverity::of,
                GitHubCodeScanningAlertRuleSummarySeverity::value,
                "unknown-value",
                GitHubCodeScanningAlertRuleSummarySeverity.UNRECOGNIZED);
    }
}
