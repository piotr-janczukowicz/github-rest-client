package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoAutomationTasksSortTest extends AbstractClosedStringEnumTest<GitHubListRepoAutomationTasksSort> {

    GitHubListRepoAutomationTasksSortTest() {
        super(
                GitHubListRepoAutomationTasksSort.class,
                GitHubListRepoAutomationTasksSort::of,
                GitHubListRepoAutomationTasksSort::value,
                "unknown-value");
    }
}
