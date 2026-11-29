package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationDiscussionCommentCommentTypeTest
        extends AbstractOpenStringEnumTest<GitHubAutomationDiscussionCommentCommentType> {

    GitHubAutomationDiscussionCommentCommentTypeTest() {
        super(
                GitHubAutomationDiscussionCommentCommentType.class,
                GitHubAutomationDiscussionCommentCommentType::of,
                GitHubAutomationDiscussionCommentCommentType::value,
                "unknown-value",
                GitHubAutomationDiscussionCommentCommentType.UNRECOGNIZED);
    }
}
