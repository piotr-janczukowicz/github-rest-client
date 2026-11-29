package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseAppsModelPoliciesResponsePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseAppsModelPoliciesResponsePolicyState> {

    GitHubGetEnterpriseAppsModelPoliciesResponsePolicyStateTest() {
        super(
                GitHubGetEnterpriseAppsModelPoliciesResponsePolicyState.class,
                GitHubGetEnterpriseAppsModelPoliciesResponsePolicyState::of,
                GitHubGetEnterpriseAppsModelPoliciesResponsePolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseAppsModelPoliciesResponsePolicyState.UNRECOGNIZED);
    }
}
