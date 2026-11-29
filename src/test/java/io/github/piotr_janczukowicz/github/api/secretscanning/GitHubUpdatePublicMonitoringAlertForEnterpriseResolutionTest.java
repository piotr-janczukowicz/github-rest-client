package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdatePublicMonitoringAlertForEnterpriseResolutionTest
        extends AbstractClosedStringEnumTest<GitHubUpdatePublicMonitoringAlertForEnterpriseResolution> {

    GitHubUpdatePublicMonitoringAlertForEnterpriseResolutionTest() {
        super(
                GitHubUpdatePublicMonitoringAlertForEnterpriseResolution.class,
                GitHubUpdatePublicMonitoringAlertForEnterpriseResolution::of,
                GitHubUpdatePublicMonitoringAlertForEnterpriseResolution::value,
                "unknown-value");
    }
}
