package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCreateTaskInRepoResponseArtifactTypeTest
        extends AbstractOpenStringEnumTest<GitHubCreateTaskInRepoResponseArtifactType> {

    GitHubCreateTaskInRepoResponseArtifactTypeTest() {
        super(
                GitHubCreateTaskInRepoResponseArtifactType.class,
                GitHubCreateTaskInRepoResponseArtifactType::of,
                GitHubCreateTaskInRepoResponseArtifactType::value,
                "unknown-value",
                GitHubCreateTaskInRepoResponseArtifactType.UNRECOGNIZED);
    }
}
