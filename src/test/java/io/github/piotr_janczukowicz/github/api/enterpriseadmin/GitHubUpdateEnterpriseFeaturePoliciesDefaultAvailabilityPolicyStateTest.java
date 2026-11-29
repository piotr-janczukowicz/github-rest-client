package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState> {

    GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState.class,
                GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState::of,
                GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState::value,
                "unknown-value");
    }
}
