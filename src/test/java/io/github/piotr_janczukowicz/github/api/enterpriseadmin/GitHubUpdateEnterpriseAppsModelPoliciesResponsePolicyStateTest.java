package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyState> {

    GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyStateTest() {
        super(
                GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyState.class,
                GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyState::of,
                GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyState.UNRECOGNIZED);
    }
}
