package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByIdResponseArtifactProviderTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByIdResponseArtifactProvider> {

    GitHubGetTaskByIdResponseArtifactProviderTest() {
        super(
                GitHubGetTaskByIdResponseArtifactProvider.class,
                GitHubGetTaskByIdResponseArtifactProvider::of,
                GitHubGetTaskByIdResponseArtifactProvider::value,
                "unknown-value",
                GitHubGetTaskByIdResponseArtifactProvider.UNRECOGNIZED);
    }
}
