package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDiscussionStateReasonTest extends AbstractOpenStringEnumTest<GitHubDiscussionStateReason> {

    GitHubDiscussionStateReasonTest() {
        super(
                GitHubDiscussionStateReason.class,
                GitHubDiscussionStateReason::of,
                GitHubDiscussionStateReason::value,
                "unknown-value",
                GitHubDiscussionStateReason.UNRECOGNIZED);
    }
}
