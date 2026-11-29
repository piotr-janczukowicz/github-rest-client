package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateOrganizationModelPoliciesModelPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateOrganizationModelPoliciesModelPolicyState> {

    GitHubUpdateOrganizationModelPoliciesModelPolicyStateTest() {
        super(
                GitHubUpdateOrganizationModelPoliciesModelPolicyState.class,
                GitHubUpdateOrganizationModelPoliciesModelPolicyState::of,
                GitHubUpdateOrganizationModelPoliciesModelPolicyState::value,
                "unknown-value");
    }
}
