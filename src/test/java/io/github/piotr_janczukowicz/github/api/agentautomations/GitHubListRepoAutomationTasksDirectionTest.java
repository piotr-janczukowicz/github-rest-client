package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoAutomationTasksDirectionTest
        extends AbstractClosedStringEnumTest<GitHubListRepoAutomationTasksDirection> {

    GitHubListRepoAutomationTasksDirectionTest() {
        super(
                GitHubListRepoAutomationTasksDirection.class,
                GitHubListRepoAutomationTasksDirection::of,
                GitHubListRepoAutomationTasksDirection::value,
                "unknown-value");
    }
}
