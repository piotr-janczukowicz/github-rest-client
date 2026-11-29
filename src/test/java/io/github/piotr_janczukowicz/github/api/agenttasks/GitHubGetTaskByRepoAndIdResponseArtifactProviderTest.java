package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByRepoAndIdResponseArtifactProviderTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByRepoAndIdResponseArtifactProvider> {

    GitHubGetTaskByRepoAndIdResponseArtifactProviderTest() {
        super(
                GitHubGetTaskByRepoAndIdResponseArtifactProvider.class,
                GitHubGetTaskByRepoAndIdResponseArtifactProvider::of,
                GitHubGetTaskByRepoAndIdResponseArtifactProvider::value,
                "unknown-value",
                GitHubGetTaskByRepoAndIdResponseArtifactProvider.UNRECOGNIZED);
    }
}
