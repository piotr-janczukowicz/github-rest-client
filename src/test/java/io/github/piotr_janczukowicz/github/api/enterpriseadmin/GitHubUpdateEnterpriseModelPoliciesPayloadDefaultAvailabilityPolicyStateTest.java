package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState> {

    GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState.class,
                GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState::of,
                GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState::value,
                "unknown-value");
    }
}
