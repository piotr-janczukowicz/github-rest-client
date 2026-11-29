package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState> {

    GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState.class,
                GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState::of,
                GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState::value,
                "unknown-value",
                GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState.UNRECOGNIZED);
    }
}
