package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState> {

    GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState.class,
                GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState::of,
                GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState.UNRECOGNIZED);
    }
}
