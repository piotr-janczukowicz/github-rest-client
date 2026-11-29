package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPublicMonitoringAlertAttributionMethodTest
        extends AbstractOpenStringEnumTest<GitHubPublicMonitoringAlertAttributionMethod> {

    GitHubPublicMonitoringAlertAttributionMethodTest() {
        super(
                GitHubPublicMonitoringAlertAttributionMethod.class,
                GitHubPublicMonitoringAlertAttributionMethod::of,
                GitHubPublicMonitoringAlertAttributionMethod::value,
                "unknown-value",
                GitHubPublicMonitoringAlertAttributionMethod.UNRECOGNIZED);
    }
}
