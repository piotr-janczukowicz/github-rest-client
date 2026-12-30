package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListOrgBypassRequestsTimePeriodTest
        extends AbstractClosedStringEnumTest<GitHubListOrgBypassRequestsTimePeriod> {

    GitHubListOrgBypassRequestsTimePeriodTest() {
        super(
                GitHubListOrgBypassRequestsTimePeriod.class,
                GitHubListOrgBypassRequestsTimePeriod::of,
                GitHubListOrgBypassRequestsTimePeriod::value,
                "unknown-value");
    }
}
