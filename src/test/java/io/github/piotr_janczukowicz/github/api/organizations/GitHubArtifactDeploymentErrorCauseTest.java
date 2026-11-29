package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubArtifactDeploymentErrorCauseTest extends AbstractOpenStringEnumTest<GitHubArtifactDeploymentErrorCause> {

    GitHubArtifactDeploymentErrorCauseTest() {
        super(
                GitHubArtifactDeploymentErrorCause.class,
                GitHubArtifactDeploymentErrorCause::of,
                GitHubArtifactDeploymentErrorCause::value,
                "unknown-value",
                GitHubArtifactDeploymentErrorCause.UNRECOGNIZED);
    }
}
