package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListTasksSortTest extends AbstractClosedStringEnumTest<GitHubListTasksSort> {

    GitHubListTasksSortTest() {
        super(GitHubListTasksSort.class, GitHubListTasksSort::of, GitHubListTasksSort::value, "unknown-value");
    }
}
