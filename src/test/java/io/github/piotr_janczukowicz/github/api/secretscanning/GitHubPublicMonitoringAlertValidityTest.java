package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPublicMonitoringAlertValidityTest extends AbstractOpenStringEnumTest<GitHubPublicMonitoringAlertValidity> {

    GitHubPublicMonitoringAlertValidityTest() {
        super(
                GitHubPublicMonitoringAlertValidity.class,
                GitHubPublicMonitoringAlertValidity::of,
                GitHubPublicMonitoringAlertValidity::value,
                "unknown-value",
                GitHubPublicMonitoringAlertValidity.UNRECOGNIZED);
    }
}
