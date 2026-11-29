package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMergeCommitMessageTest extends AbstractOpenStringEnumTest<GitHubMergeCommitMessage> {

    GitHubMergeCommitMessageTest() {
        super(
                GitHubMergeCommitMessage.class,
                GitHubMergeCommitMessage::of,
                GitHubMergeCommitMessage::value,
                "unknown-value",
                GitHubMergeCommitMessage.UNRECOGNIZED);
    }
}
