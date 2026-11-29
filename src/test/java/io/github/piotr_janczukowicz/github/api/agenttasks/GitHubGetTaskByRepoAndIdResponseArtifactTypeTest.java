package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByRepoAndIdResponseArtifactTypeTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByRepoAndIdResponseArtifactType> {

    GitHubGetTaskByRepoAndIdResponseArtifactTypeTest() {
        super(
                GitHubGetTaskByRepoAndIdResponseArtifactType.class,
                GitHubGetTaskByRepoAndIdResponseArtifactType::of,
                GitHubGetTaskByRepoAndIdResponseArtifactType::value,
                "unknown-value",
                GitHubGetTaskByRepoAndIdResponseArtifactType.UNRECOGNIZED);
    }
}
