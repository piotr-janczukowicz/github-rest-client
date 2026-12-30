package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListEnterpriseDismissalRequestsTimePeriodTest
        extends AbstractClosedStringEnumTest<GitHubListEnterpriseDismissalRequestsTimePeriod> {

    GitHubListEnterpriseDismissalRequestsTimePeriodTest() {
        super(
                GitHubListEnterpriseDismissalRequestsTimePeriod.class,
                GitHubListEnterpriseDismissalRequestsTimePeriod::of,
                GitHubListEnterpriseDismissalRequestsTimePeriod::value,
                "unknown-value");
    }
}
