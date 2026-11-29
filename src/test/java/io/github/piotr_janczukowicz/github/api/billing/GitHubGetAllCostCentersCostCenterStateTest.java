package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetAllCostCentersCostCenterStateTest
        extends AbstractOpenStringEnumTest<GitHubGetAllCostCentersCostCenterState> {

    GitHubGetAllCostCentersCostCenterStateTest() {
        super(
                GitHubGetAllCostCentersCostCenterState.class,
                GitHubGetAllCostCentersCostCenterState::of,
                GitHubGetAllCostCentersCostCenterState::value,
                "unknown-value",
                GitHubGetAllCostCentersCostCenterState.UNRECOGNIZED);
    }
}
