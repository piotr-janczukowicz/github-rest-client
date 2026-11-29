package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListRepoAutomationTasksTaskCreatorTypeTest
        extends AbstractOpenStringEnumTest<GitHubListRepoAutomationTasksTaskCreatorType> {

    GitHubListRepoAutomationTasksTaskCreatorTypeTest() {
        super(
                GitHubListRepoAutomationTasksTaskCreatorType.class,
                GitHubListRepoAutomationTasksTaskCreatorType::of,
                GitHubListRepoAutomationTasksTaskCreatorType::value,
                "unknown-value",
                GitHubListRepoAutomationTasksTaskCreatorType.UNRECOGNIZED);
    }
}
