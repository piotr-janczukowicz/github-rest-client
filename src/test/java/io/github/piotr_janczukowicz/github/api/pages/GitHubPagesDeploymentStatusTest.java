package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPagesDeploymentStatusTest extends AbstractOpenStringEnumTest<GitHubPagesDeploymentStatus> {

    GitHubPagesDeploymentStatusTest() {
        super(
                GitHubPagesDeploymentStatus.class,
                GitHubPagesDeploymentStatus::of,
                GitHubPagesDeploymentStatus::value,
                "unknown-value",
                GitHubPagesDeploymentStatus.UNRECOGNIZED);
    }
}
