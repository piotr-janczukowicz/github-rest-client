package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListTasksForRepoSortTest extends AbstractClosedStringEnumTest<GitHubListTasksForRepoSort> {

    GitHubListTasksForRepoSortTest() {
        super(
                GitHubListTasksForRepoSort.class,
                GitHubListTasksForRepoSort::of,
                GitHubListTasksForRepoSort::value,
                "unknown-value");
    }
}
