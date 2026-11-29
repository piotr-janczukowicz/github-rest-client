package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyStateTest
        extends AbstractOpenStringEnumTest<
                GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState> {

    GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState.class,
                GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState::of,
                GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState::value,
                "unknown-value",
                GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState.UNRECOGNIZED);
    }
}
