package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUpdateCostCenterStateTest extends AbstractOpenStringEnumTest<GitHubUpdateCostCenterState> {

    GitHubUpdateCostCenterStateTest() {
        super(
                GitHubUpdateCostCenterState.class,
                GitHubUpdateCostCenterState::of,
                GitHubUpdateCostCenterState::value,
                "unknown-value",
                GitHubUpdateCostCenterState.UNRECOGNIZED);
    }
}
