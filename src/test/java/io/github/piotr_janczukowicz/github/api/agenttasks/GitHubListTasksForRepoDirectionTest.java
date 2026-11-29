package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListTasksForRepoDirectionTest extends AbstractClosedStringEnumTest<GitHubListTasksForRepoDirection> {

    GitHubListTasksForRepoDirectionTest() {
        super(
                GitHubListTasksForRepoDirection.class,
                GitHubListTasksForRepoDirection::of,
                GitHubListTasksForRepoDirection::value,
                "unknown-value");
    }
}
