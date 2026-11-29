package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState> {

    GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState.class,
                GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState::of,
                GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState::value,
                "unknown-value",
                GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState.UNRECOGNIZED);
    }
}
