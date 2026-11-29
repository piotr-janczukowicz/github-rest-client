package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubArtifactDeploymentStatusTest extends AbstractClosedStringEnumTest<GitHubArtifactDeploymentStatus> {

    GitHubArtifactDeploymentStatusTest() {
        super(
                GitHubArtifactDeploymentStatus.class,
                GitHubArtifactDeploymentStatus::of,
                GitHubArtifactDeploymentStatus::value,
                "unknown-value");
    }
}
