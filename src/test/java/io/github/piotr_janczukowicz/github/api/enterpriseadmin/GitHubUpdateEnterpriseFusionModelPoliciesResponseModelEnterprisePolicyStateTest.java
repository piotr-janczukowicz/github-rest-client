package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyStateTest
        extends AbstractOpenStringEnumTest<
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState> {

    GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyStateTest() {
        super(
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState.class,
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState::of,
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState::value,
                "unknown-value",
                GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState.UNRECOGNIZED);
    }
}
