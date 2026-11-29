package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCodeScanningSecurityAlertsThresholdTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCodeScanningSecurityAlertsThreshold> {

    GitHubRepositoryRuleCodeScanningSecurityAlertsThresholdTest() {
        super(
                GitHubRepositoryRuleCodeScanningSecurityAlertsThreshold.class,
                GitHubRepositoryRuleCodeScanningSecurityAlertsThreshold::of,
                GitHubRepositoryRuleCodeScanningSecurityAlertsThreshold::value,
                "unknown-value",
                GitHubRepositoryRuleCodeScanningSecurityAlertsThreshold.UNRECOGNIZED);
    }
}
