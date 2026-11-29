package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListTasksForRepoTaskArtifactProviderTest
        extends AbstractOpenStringEnumTest<GitHubListTasksForRepoTaskArtifactProvider> {

    GitHubListTasksForRepoTaskArtifactProviderTest() {
        super(
                GitHubListTasksForRepoTaskArtifactProvider.class,
                GitHubListTasksForRepoTaskArtifactProvider::of,
                GitHubListTasksForRepoTaskArtifactProvider::value,
                "unknown-value",
                GitHubListTasksForRepoTaskArtifactProvider.UNRECOGNIZED);
    }
}
