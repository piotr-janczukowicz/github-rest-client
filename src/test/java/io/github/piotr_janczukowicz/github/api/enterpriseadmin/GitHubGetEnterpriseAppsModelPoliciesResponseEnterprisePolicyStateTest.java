package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyState> {

    GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyStateTest() {
        super(
                GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyState.class,
                GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyState::of,
                GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyState.UNRECOGNIZED);
    }
}
