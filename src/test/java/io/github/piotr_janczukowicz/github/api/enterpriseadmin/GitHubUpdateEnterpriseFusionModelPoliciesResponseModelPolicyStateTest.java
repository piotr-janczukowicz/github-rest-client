package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState> {

    GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState.class,
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState::of,
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState.UNRECOGNIZED);
    }
}
