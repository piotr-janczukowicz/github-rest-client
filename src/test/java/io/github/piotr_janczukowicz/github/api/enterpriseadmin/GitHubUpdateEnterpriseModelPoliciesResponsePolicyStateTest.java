package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseModelPoliciesResponsePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubUpdateEnterpriseModelPoliciesResponsePolicyState> {

    GitHubUpdateEnterpriseModelPoliciesResponsePolicyStateTest() {
        super(
                GitHubUpdateEnterpriseModelPoliciesResponsePolicyState.class,
                GitHubUpdateEnterpriseModelPoliciesResponsePolicyState::of,
                GitHubUpdateEnterpriseModelPoliciesResponsePolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseModelPoliciesResponsePolicyState.UNRECOGNIZED);
    }
}
