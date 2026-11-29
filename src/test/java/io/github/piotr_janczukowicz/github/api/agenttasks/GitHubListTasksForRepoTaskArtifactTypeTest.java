package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListTasksForRepoTaskArtifactTypeTest
        extends AbstractOpenStringEnumTest<GitHubListTasksForRepoTaskArtifactType> {

    GitHubListTasksForRepoTaskArtifactTypeTest() {
        super(
                GitHubListTasksForRepoTaskArtifactType.class,
                GitHubListTasksForRepoTaskArtifactType::of,
                GitHubListTasksForRepoTaskArtifactType::value,
                "unknown-value",
                GitHubListTasksForRepoTaskArtifactType.UNRECOGNIZED);
    }
}
