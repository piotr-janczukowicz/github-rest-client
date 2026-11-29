package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMilestoneStateTest extends AbstractOpenStringEnumTest<GitHubMilestoneState> {

    GitHubMilestoneStateTest() {
        super(
                GitHubMilestoneState.class,
                GitHubMilestoneState::of,
                GitHubMilestoneState::value,
                "unknown-value",
                GitHubMilestoneState.UNRECOGNIZED);
    }
}
