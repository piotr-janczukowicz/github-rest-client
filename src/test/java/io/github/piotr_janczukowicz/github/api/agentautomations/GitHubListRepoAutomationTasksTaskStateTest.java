package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListRepoAutomationTasksTaskStateTest
        extends AbstractOpenStringEnumTest<GitHubListRepoAutomationTasksTaskState> {

    GitHubListRepoAutomationTasksTaskStateTest() {
        super(
                GitHubListRepoAutomationTasksTaskState.class,
                GitHubListRepoAutomationTasksTaskState::of,
                GitHubListRepoAutomationTasksTaskState::value,
                "unknown-value",
                GitHubListRepoAutomationTasksTaskState.UNRECOGNIZED);
    }
}
