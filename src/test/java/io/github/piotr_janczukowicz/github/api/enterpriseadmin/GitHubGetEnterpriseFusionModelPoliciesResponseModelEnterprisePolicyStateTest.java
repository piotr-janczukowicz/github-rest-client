package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState> {

    GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyStateTest() {
        super(
                GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState.class,
                GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState::of,
                GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState::value,
                "unknown-value",
                GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState.UNRECOGNIZED);
    }
}
