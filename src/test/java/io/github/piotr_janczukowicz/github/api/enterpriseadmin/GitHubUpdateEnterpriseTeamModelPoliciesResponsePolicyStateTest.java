package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyState> {

    GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyStateTest() {
        super(
                GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyState.class,
                GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyState::of,
                GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyState.UNRECOGNIZED);
    }
}
