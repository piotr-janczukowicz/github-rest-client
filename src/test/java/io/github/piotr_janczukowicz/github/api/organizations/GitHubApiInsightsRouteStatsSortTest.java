package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubApiInsightsRouteStatsSortTest extends AbstractClosedStringEnumTest<GitHubApiInsightsRouteStatsSort> {

    GitHubApiInsightsRouteStatsSortTest() {
        super(
                GitHubApiInsightsRouteStatsSort.class,
                GitHubApiInsightsRouteStatsSort::of,
                GitHubApiInsightsRouteStatsSort::value,
                "unknown-value");
    }
}
