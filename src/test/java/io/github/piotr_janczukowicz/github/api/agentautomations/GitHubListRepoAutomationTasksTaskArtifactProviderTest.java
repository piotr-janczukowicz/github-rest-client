package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListRepoAutomationTasksTaskArtifactProviderTest
        extends AbstractOpenStringEnumTest<GitHubListRepoAutomationTasksTaskArtifactProvider> {

    GitHubListRepoAutomationTasksTaskArtifactProviderTest() {
        super(
                GitHubListRepoAutomationTasksTaskArtifactProvider.class,
                GitHubListRepoAutomationTasksTaskArtifactProvider::of,
                GitHubListRepoAutomationTasksTaskArtifactProvider::value,
                "unknown-value",
                GitHubListRepoAutomationTasksTaskArtifactProvider.UNRECOGNIZED);
    }
}
