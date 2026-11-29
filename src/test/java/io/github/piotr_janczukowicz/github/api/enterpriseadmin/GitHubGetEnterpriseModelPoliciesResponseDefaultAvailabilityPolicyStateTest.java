package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState> {

    GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState.class,
                GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState::of,
                GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState.UNRECOGNIZED);
    }
}
