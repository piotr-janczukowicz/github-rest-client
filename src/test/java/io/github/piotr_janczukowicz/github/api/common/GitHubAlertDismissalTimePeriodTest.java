package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAlertDismissalTimePeriodTest extends AbstractClosedStringEnumTest<GitHubAlertDismissalTimePeriod> {

    GitHubAlertDismissalTimePeriodTest() {
        super(
                GitHubAlertDismissalTimePeriod.class,
                GitHubAlertDismissalTimePeriod::of,
                GitHubAlertDismissalTimePeriod::value,
                "unknown-value");
    }
}
