package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListEnterpriseBypassRequestsTimePeriodTest
        extends AbstractClosedStringEnumTest<GitHubListEnterpriseBypassRequestsTimePeriod> {

    GitHubListEnterpriseBypassRequestsTimePeriodTest() {
        super(
                GitHubListEnterpriseBypassRequestsTimePeriod.class,
                GitHubListEnterpriseBypassRequestsTimePeriod::of,
                GitHubListEnterpriseBypassRequestsTimePeriod::value,
                "unknown-value");
    }
}
