package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListMilestonesSortTest extends AbstractClosedStringEnumTest<GitHubListMilestonesSort> {

    GitHubListMilestonesSortTest() {
        super(
                GitHubListMilestonesSort.class,
                GitHubListMilestonesSort::of,
                GitHubListMilestonesSort::value,
                "unknown-value");
    }
}
