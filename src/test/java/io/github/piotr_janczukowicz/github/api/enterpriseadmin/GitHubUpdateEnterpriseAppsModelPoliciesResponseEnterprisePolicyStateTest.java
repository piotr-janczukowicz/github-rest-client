package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyState> {

    GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyStateTest() {
        super(
                GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyState.class,
                GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyState::of,
                GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyState.UNRECOGNIZED);
    }
}
