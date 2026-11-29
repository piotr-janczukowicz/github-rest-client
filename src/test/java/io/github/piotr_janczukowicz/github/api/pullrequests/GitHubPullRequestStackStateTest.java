package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestStackStateTest extends AbstractOpenStringEnumTest<GitHubPullRequestStackState> {

    GitHubPullRequestStackStateTest() {
        super(
                GitHubPullRequestStackState.class,
                GitHubPullRequestStackState::of,
                GitHubPullRequestStackState::value,
                "unknown-value",
                GitHubPullRequestStackState.UNRECOGNIZED);
    }
}
