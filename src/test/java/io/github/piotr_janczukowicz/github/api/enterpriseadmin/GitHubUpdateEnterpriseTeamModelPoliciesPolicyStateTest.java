package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseTeamModelPoliciesPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseTeamModelPoliciesPolicyState> {

    GitHubUpdateEnterpriseTeamModelPoliciesPolicyStateTest() {
        super(
                GitHubUpdateEnterpriseTeamModelPoliciesPolicyState.class,
                GitHubUpdateEnterpriseTeamModelPoliciesPolicyState::of,
                GitHubUpdateEnterpriseTeamModelPoliciesPolicyState::value,
                "unknown-value");
    }
}
