package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryActivityTimePeriodTest extends AbstractClosedStringEnumTest<GitHubRepositoryActivityTimePeriod> {

    GitHubRepositoryActivityTimePeriodTest() {
        super(
                GitHubRepositoryActivityTimePeriod.class,
                GitHubRepositoryActivityTimePeriod::of,
                GitHubRepositoryActivityTimePeriod::value,
                "unknown-value");
    }
}
