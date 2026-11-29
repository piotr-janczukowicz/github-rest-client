package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRuleSuiteTimePeriodTest extends AbstractClosedStringEnumTest<GitHubRuleSuiteTimePeriod> {

    GitHubRuleSuiteTimePeriodTest() {
        super(
                GitHubRuleSuiteTimePeriod.class,
                GitHubRuleSuiteTimePeriod::of,
                GitHubRuleSuiteTimePeriod::value,
                "unknown-value");
    }
}
