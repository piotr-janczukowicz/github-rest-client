package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyStateTest
        extends AbstractOpenStringEnumTest<
                GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState> {

    GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState.class,
                GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState::of,
                GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState.UNRECOGNIZED);
    }
}
