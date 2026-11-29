package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCodeScanningAlertsThresholdTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCodeScanningAlertsThreshold> {

    GitHubRepositoryRuleCodeScanningAlertsThresholdTest() {
        super(
                GitHubRepositoryRuleCodeScanningAlertsThreshold.class,
                GitHubRepositoryRuleCodeScanningAlertsThreshold::of,
                GitHubRepositoryRuleCodeScanningAlertsThreshold::value,
                "unknown-value",
                GitHubRepositoryRuleCodeScanningAlertsThreshold.UNRECOGNIZED);
    }
}
