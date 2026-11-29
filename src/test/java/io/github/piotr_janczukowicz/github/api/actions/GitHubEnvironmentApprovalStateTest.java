package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnvironmentApprovalStateTest extends AbstractOpenStringEnumTest<GitHubEnvironmentApprovalState> {

    GitHubEnvironmentApprovalStateTest() {
        super(
                GitHubEnvironmentApprovalState.class,
                GitHubEnvironmentApprovalState::of,
                GitHubEnvironmentApprovalState::value,
                "unknown-value",
                GitHubEnvironmentApprovalState.UNRECOGNIZED);
    }
}
