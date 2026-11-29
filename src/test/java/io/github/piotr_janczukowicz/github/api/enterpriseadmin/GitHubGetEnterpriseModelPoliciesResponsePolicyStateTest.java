package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseModelPoliciesResponsePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseModelPoliciesResponsePolicyState> {

    GitHubGetEnterpriseModelPoliciesResponsePolicyStateTest() {
        super(
                GitHubGetEnterpriseModelPoliciesResponsePolicyState.class,
                GitHubGetEnterpriseModelPoliciesResponsePolicyState::of,
                GitHubGetEnterpriseModelPoliciesResponsePolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseModelPoliciesResponsePolicyState.UNRECOGNIZED);
    }
}
