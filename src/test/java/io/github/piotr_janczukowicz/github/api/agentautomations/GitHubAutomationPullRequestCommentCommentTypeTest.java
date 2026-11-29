package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationPullRequestCommentCommentTypeTest
        extends AbstractOpenStringEnumTest<GitHubAutomationPullRequestCommentCommentType> {

    GitHubAutomationPullRequestCommentCommentTypeTest() {
        super(
                GitHubAutomationPullRequestCommentCommentType.class,
                GitHubAutomationPullRequestCommentCommentType::of,
                GitHubAutomationPullRequestCommentCommentType::value,
                "unknown-value",
                GitHubAutomationPullRequestCommentCommentType.UNRECOGNIZED);
    }
}
