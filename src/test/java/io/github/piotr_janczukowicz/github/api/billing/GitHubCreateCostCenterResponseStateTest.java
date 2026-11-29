package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCreateCostCenterResponseStateTest extends AbstractOpenStringEnumTest<GitHubCreateCostCenterResponseState> {

    GitHubCreateCostCenterResponseStateTest() {
        super(
                GitHubCreateCostCenterResponseState.class,
                GitHubCreateCostCenterResponseState::of,
                GitHubCreateCostCenterResponseState::value,
                "unknown-value",
                GitHubCreateCostCenterResponseState.UNRECOGNIZED);
    }
}
