package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDiscussionStateTest extends AbstractOpenStringEnumTest<GitHubDiscussionState> {

    GitHubDiscussionStateTest() {
        super(
                GitHubDiscussionState.class,
                GitHubDiscussionState::of,
                GitHubDiscussionState::value,
                "unknown-value",
                GitHubDiscussionState.UNRECOGNIZED);
    }
}
