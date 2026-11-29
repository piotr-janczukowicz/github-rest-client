package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListTasksTaskArtifactProviderTest extends AbstractOpenStringEnumTest<GitHubListTasksTaskArtifactProvider> {

    GitHubListTasksTaskArtifactProviderTest() {
        super(
                GitHubListTasksTaskArtifactProvider.class,
                GitHubListTasksTaskArtifactProvider::of,
                GitHubListTasksTaskArtifactProvider::value,
                "unknown-value",
                GitHubListTasksTaskArtifactProvider.UNRECOGNIZED);
    }
}
