package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListTasksTaskArtifactTypeTest extends AbstractOpenStringEnumTest<GitHubListTasksTaskArtifactType> {

    GitHubListTasksTaskArtifactTypeTest() {
        super(
                GitHubListTasksTaskArtifactType.class,
                GitHubListTasksTaskArtifactType::of,
                GitHubListTasksTaskArtifactType::value,
                "unknown-value",
                GitHubListTasksTaskArtifactType.UNRECOGNIZED);
    }
}
