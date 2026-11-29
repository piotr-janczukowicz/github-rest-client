package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDeploymentStatusStateTest extends AbstractOpenStringEnumTest<GitHubDeploymentStatusState> {

    GitHubDeploymentStatusStateTest() {
        super(
                GitHubDeploymentStatusState.class,
                GitHubDeploymentStatusState::of,
                GitHubDeploymentStatusState::value,
                "unknown-value",
                GitHubDeploymentStatusState.UNRECOGNIZED);
    }
}
