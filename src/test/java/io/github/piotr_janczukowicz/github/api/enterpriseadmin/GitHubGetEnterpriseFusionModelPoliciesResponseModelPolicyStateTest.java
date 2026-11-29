package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyState> {

    GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyStateTest() {
        super(
                GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyState.class,
                GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyState::of,
                GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyState.UNRECOGNIZED);
    }
}
