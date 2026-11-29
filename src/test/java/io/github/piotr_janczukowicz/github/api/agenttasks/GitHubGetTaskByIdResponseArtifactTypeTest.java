package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByIdResponseArtifactTypeTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByIdResponseArtifactType> {

    GitHubGetTaskByIdResponseArtifactTypeTest() {
        super(
                GitHubGetTaskByIdResponseArtifactType.class,
                GitHubGetTaskByIdResponseArtifactType::of,
                GitHubGetTaskByIdResponseArtifactType::value,
                "unknown-value",
                GitHubGetTaskByIdResponseArtifactType.UNRECOGNIZED);
    }
}
