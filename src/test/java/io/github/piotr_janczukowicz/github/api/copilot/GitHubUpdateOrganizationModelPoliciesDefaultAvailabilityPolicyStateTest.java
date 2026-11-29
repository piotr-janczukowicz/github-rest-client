package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyState> {

    GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyState.class,
                GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyState::of,
                GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyState::value,
                "unknown-value");
    }
}
