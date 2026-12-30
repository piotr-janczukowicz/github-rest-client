package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoBypassRequestsTimePeriodTest
        extends AbstractClosedStringEnumTest<GitHubListRepoBypassRequestsTimePeriod> {

    GitHubListRepoBypassRequestsTimePeriodTest() {
        super(
                GitHubListRepoBypassRequestsTimePeriod.class,
                GitHubListRepoBypassRequestsTimePeriod::of,
                GitHubListRepoBypassRequestsTimePeriod::value,
                "unknown-value");
    }
}
