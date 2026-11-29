package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyState> {

    GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyState.class,
                GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyState::of,
                GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyState::value,
                "unknown-value");
    }
}
