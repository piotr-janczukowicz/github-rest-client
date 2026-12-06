package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDeleteCostCenterStateTest extends AbstractOpenStringEnumTest<GitHubDeleteCostCenterState> {

    GitHubDeleteCostCenterStateTest() {
        super(
                GitHubDeleteCostCenterState.class,
                GitHubDeleteCostCenterState::of,
                GitHubDeleteCostCenterState::value,
                "unknown-value",
                GitHubDeleteCostCenterState.UNRECOGNIZED);
    }
}
