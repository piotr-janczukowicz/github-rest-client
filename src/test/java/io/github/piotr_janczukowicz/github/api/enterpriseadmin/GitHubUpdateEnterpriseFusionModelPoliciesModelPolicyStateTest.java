package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyState> {

    GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyState.class,
                GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyState::of,
                GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyState::value,
                "unknown-value");
    }
}
