package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRecentAnalysesSortTest extends AbstractClosedStringEnumTest<GitHubListRecentAnalysesSort> {

    GitHubListRecentAnalysesSortTest() {
        super(
                GitHubListRecentAnalysesSort.class,
                GitHubListRecentAnalysesSort::of,
                GitHubListRecentAnalysesSort::value,
                "unknown-value");
    }
}
