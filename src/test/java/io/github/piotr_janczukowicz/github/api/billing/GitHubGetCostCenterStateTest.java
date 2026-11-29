package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetCostCenterStateTest extends AbstractOpenStringEnumTest<GitHubGetCostCenterState> {

    GitHubGetCostCenterStateTest() {
        super(
                GitHubGetCostCenterState.class,
                GitHubGetCostCenterState::of,
                GitHubGetCostCenterState::value,
                "unknown-value",
                GitHubGetCostCenterState.UNRECOGNIZED);
    }
}
