package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState> {

    GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState.class,
                GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState::of,
                GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState.UNRECOGNIZED);
    }
}
