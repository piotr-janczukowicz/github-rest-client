package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListRepoAutomationTasksTaskArtifactTypeTest
        extends AbstractOpenStringEnumTest<GitHubListRepoAutomationTasksTaskArtifactType> {

    GitHubListRepoAutomationTasksTaskArtifactTypeTest() {
        super(
                GitHubListRepoAutomationTasksTaskArtifactType.class,
                GitHubListRepoAutomationTasksTaskArtifactType::of,
                GitHubListRepoAutomationTasksTaskArtifactType::value,
                "unknown-value",
                GitHubListRepoAutomationTasksTaskArtifactType.UNRECOGNIZED);
    }
}
