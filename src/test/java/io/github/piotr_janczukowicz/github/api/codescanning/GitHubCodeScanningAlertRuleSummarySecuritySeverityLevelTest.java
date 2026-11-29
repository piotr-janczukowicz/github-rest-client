package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertRuleSummarySecuritySeverityLevelTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel> {

    GitHubCodeScanningAlertRuleSummarySecuritySeverityLevelTest() {
        super(
                GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel.class,
                GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel::of,
                GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel::value,
                "unknown-value",
                GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel.UNRECOGNIZED);
    }
}
