package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyStateTest
        extends AbstractOpenStringEnumTest<
                GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState> {

    GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState.class,
                GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState::of,
                GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState::value,
                "unknown-value",
                GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState.UNRECOGNIZED);
    }
}
