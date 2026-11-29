package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertRuleSecuritySeverityLevelTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertRuleSecuritySeverityLevel> {

    GitHubCodeScanningAlertRuleSecuritySeverityLevelTest() {
        super(
                GitHubCodeScanningAlertRuleSecuritySeverityLevel.class,
                GitHubCodeScanningAlertRuleSecuritySeverityLevel::of,
                GitHubCodeScanningAlertRuleSecuritySeverityLevel::value,
                "unknown-value",
                GitHubCodeScanningAlertRuleSecuritySeverityLevel.UNRECOGNIZED);
    }
}
