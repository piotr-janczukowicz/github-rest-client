package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCreateTaskInRepoResponseArtifactProviderTest
        extends AbstractOpenStringEnumTest<GitHubCreateTaskInRepoResponseArtifactProvider> {

    GitHubCreateTaskInRepoResponseArtifactProviderTest() {
        super(
                GitHubCreateTaskInRepoResponseArtifactProvider.class,
                GitHubCreateTaskInRepoResponseArtifactProvider::of,
                GitHubCreateTaskInRepoResponseArtifactProvider::value,
                "unknown-value",
                GitHubCreateTaskInRepoResponseArtifactProvider.UNRECOGNIZED);
    }
}
