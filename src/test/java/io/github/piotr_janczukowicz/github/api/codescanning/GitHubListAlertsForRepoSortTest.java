package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListAlertsForRepoSortTest extends AbstractClosedStringEnumTest<GitHubListAlertsForRepoSort> {

    GitHubListAlertsForRepoSortTest() {
        super(
                GitHubListAlertsForRepoSort.class,
                GitHubListAlertsForRepoSort::of,
                GitHubListAlertsForRepoSort::value,
                "unknown-value");
    }
}
