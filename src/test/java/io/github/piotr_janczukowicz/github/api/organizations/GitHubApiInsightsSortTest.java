package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubApiInsightsSortTest extends AbstractClosedStringEnumTest<GitHubApiInsightsSort> {

    GitHubApiInsightsSortTest() {
        super(GitHubApiInsightsSort.class, GitHubApiInsightsSort::of, GitHubApiInsightsSort::value, "unknown-value");
    }
}
