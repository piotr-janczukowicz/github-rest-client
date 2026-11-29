package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateOrganizationModelPoliciesResponseModelPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubUpdateOrganizationModelPoliciesResponseModelPolicyState> {

    GitHubUpdateOrganizationModelPoliciesResponseModelPolicyStateTest() {
        super(
                GitHubUpdateOrganizationModelPoliciesResponseModelPolicyState.class,
                GitHubUpdateOrganizationModelPoliciesResponseModelPolicyState::of,
                GitHubUpdateOrganizationModelPoliciesResponseModelPolicyState::value,
                "unknown-value",
                GitHubUpdateOrganizationModelPoliciesResponseModelPolicyState.UNRECOGNIZED);
    }
}
