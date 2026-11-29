package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAutomationPullRequestCommentCommentTypeInputTest
        extends AbstractClosedStringEnumTest<GitHubAutomationPullRequestCommentCommentTypeInput> {

    GitHubAutomationPullRequestCommentCommentTypeInputTest() {
        super(
                GitHubAutomationPullRequestCommentCommentTypeInput.class,
                GitHubAutomationPullRequestCommentCommentTypeInput::of,
                GitHubAutomationPullRequestCommentCommentTypeInput::value,
                "unknown-value");
    }
}
