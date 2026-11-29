package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseTeamModelPoliciesResponsePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseTeamModelPoliciesResponsePolicyState> {

    GitHubGetEnterpriseTeamModelPoliciesResponsePolicyStateTest() {
        super(
                GitHubGetEnterpriseTeamModelPoliciesResponsePolicyState.class,
                GitHubGetEnterpriseTeamModelPoliciesResponsePolicyState::of,
                GitHubGetEnterpriseTeamModelPoliciesResponsePolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseTeamModelPoliciesResponsePolicyState.UNRECOGNIZED);
    }
}
