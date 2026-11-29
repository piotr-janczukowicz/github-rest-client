package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPublicMonitoringAlertResolutionTest
        extends AbstractOpenStringEnumTest<GitHubPublicMonitoringAlertResolution> {

    GitHubPublicMonitoringAlertResolutionTest() {
        super(
                GitHubPublicMonitoringAlertResolution.class,
                GitHubPublicMonitoringAlertResolution::of,
                GitHubPublicMonitoringAlertResolution::value,
                "unknown-value",
                GitHubPublicMonitoringAlertResolution.UNRECOGNIZED);
    }
}
