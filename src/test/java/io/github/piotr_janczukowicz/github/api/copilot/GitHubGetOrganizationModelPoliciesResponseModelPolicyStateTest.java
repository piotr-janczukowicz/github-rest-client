package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetOrganizationModelPoliciesResponseModelPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetOrganizationModelPoliciesResponseModelPolicyState> {

    GitHubGetOrganizationModelPoliciesResponseModelPolicyStateTest() {
        super(
                GitHubGetOrganizationModelPoliciesResponseModelPolicyState.class,
                GitHubGetOrganizationModelPoliciesResponseModelPolicyState::of,
                GitHubGetOrganizationModelPoliciesResponseModelPolicyState::value,
                "unknown-value",
                GitHubGetOrganizationModelPoliciesResponseModelPolicyState.UNRECOGNIZED);
    }
}
