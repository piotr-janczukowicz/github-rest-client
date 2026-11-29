package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDeploymentReviewerTypeTest extends AbstractOpenStringEnumTest<GitHubDeploymentReviewerType> {

    GitHubDeploymentReviewerTypeTest() {
        super(
                GitHubDeploymentReviewerType.class,
                GitHubDeploymentReviewerType::of,
                GitHubDeploymentReviewerType::value,
                "unknown-value",
                GitHubDeploymentReviewerType.UNRECOGNIZED);
    }
}
