package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyState> {

    GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyStateTest() {
        super(
                GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyState.class,
                GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyState::of,
                GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyState.UNRECOGNIZED);
    }
}
