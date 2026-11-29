package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestUpdateStateTest extends AbstractOpenStringEnumTest<GitHubPullRequestUpdateState> {

    GitHubPullRequestUpdateStateTest() {
        super(
                GitHubPullRequestUpdateState.class,
                GitHubPullRequestUpdateState::of,
                GitHubPullRequestUpdateState::value,
                "unknown-value",
                GitHubPullRequestUpdateState.UNRECOGNIZED);
    }
}
