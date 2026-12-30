package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoDismissalRequestsTimePeriodTest
        extends AbstractClosedStringEnumTest<GitHubListRepoDismissalRequestsTimePeriod> {

    GitHubListRepoDismissalRequestsTimePeriodTest() {
        super(
                GitHubListRepoDismissalRequestsTimePeriod.class,
                GitHubListRepoDismissalRequestsTimePeriod::of,
                GitHubListRepoDismissalRequestsTimePeriod::value,
                "unknown-value");
    }
}
