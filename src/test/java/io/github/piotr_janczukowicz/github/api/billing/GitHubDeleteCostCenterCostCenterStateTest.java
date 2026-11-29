package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDeleteCostCenterCostCenterStateTest
        extends AbstractOpenStringEnumTest<GitHubDeleteCostCenterCostCenterState> {

    GitHubDeleteCostCenterCostCenterStateTest() {
        super(
                GitHubDeleteCostCenterCostCenterState.class,
                GitHubDeleteCostCenterCostCenterState::of,
                GitHubDeleteCostCenterCostCenterState::value,
                "unknown-value",
                GitHubDeleteCostCenterCostCenterState.UNRECOGNIZED);
    }
}
