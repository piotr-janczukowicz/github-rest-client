package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAutomationDiscussionCommentCommentTypeInputTest
        extends AbstractClosedStringEnumTest<GitHubAutomationDiscussionCommentCommentTypeInput> {

    GitHubAutomationDiscussionCommentCommentTypeInputTest() {
        super(
                GitHubAutomationDiscussionCommentCommentTypeInput.class,
                GitHubAutomationDiscussionCommentCommentTypeInput::of,
                GitHubAutomationDiscussionCommentCommentTypeInput::value,
                "unknown-value");
    }
}
