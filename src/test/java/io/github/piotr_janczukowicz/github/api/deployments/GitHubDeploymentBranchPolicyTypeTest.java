package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDeploymentBranchPolicyTypeTest extends AbstractOpenStringEnumTest<GitHubDeploymentBranchPolicyType> {

    GitHubDeploymentBranchPolicyTypeTest() {
        super(
                GitHubDeploymentBranchPolicyType.class,
                GitHubDeploymentBranchPolicyType::of,
                GitHubDeploymentBranchPolicyType::value,
                "unknown-value",
                GitHubDeploymentBranchPolicyType.UNRECOGNIZED);
    }
}
