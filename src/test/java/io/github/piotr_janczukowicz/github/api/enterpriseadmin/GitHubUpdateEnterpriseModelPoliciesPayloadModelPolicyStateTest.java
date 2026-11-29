package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState> {

    GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState.class,
                GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState::of,
                GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState::value,
                "unknown-value");
    }
}
