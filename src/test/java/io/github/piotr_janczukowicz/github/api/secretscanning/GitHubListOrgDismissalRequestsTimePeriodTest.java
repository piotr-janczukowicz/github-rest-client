package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListOrgDismissalRequestsTimePeriodTest
        extends AbstractClosedStringEnumTest<GitHubListOrgDismissalRequestsTimePeriod> {

    GitHubListOrgDismissalRequestsTimePeriodTest() {
        super(
                GitHubListOrgDismissalRequestsTimePeriod.class,
                GitHubListOrgDismissalRequestsTimePeriod::of,
                GitHubListOrgDismissalRequestsTimePeriod::value,
                "unknown-value");
    }
}
