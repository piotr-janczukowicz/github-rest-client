package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyState> {

    GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyStateTest() {
        super(
                GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyState.class,
                GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyState::of,
                GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyState.UNRECOGNIZED);
    }
}
