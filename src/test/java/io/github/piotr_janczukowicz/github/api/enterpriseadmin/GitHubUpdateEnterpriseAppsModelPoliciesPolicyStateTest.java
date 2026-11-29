package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseAppsModelPoliciesPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseAppsModelPoliciesPolicyState> {

    GitHubUpdateEnterpriseAppsModelPoliciesPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseAppsModelPoliciesPolicyState.class,
                GitHubUpdateEnterpriseAppsModelPoliciesPolicyState::of,
                GitHubUpdateEnterpriseAppsModelPoliciesPolicyState::value,
                "unknown-value");
    }
}
