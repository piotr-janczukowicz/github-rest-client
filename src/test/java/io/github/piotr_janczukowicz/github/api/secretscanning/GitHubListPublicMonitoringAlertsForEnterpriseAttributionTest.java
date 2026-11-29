package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPublicMonitoringAlertsForEnterpriseAttributionTest
        extends AbstractClosedStringEnumTest<GitHubListPublicMonitoringAlertsForEnterpriseAttribution> {

    GitHubListPublicMonitoringAlertsForEnterpriseAttributionTest() {
        super(
                GitHubListPublicMonitoringAlertsForEnterpriseAttribution.class,
                GitHubListPublicMonitoringAlertsForEnterpriseAttribution::of,
                GitHubListPublicMonitoringAlertsForEnterpriseAttribution::value,
                "unknown-value");
    }
}
