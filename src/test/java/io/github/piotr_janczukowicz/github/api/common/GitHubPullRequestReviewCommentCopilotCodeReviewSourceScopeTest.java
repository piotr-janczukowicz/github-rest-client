package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewCommentCopilotCodeReviewSourceScopeTest
        extends AbstractOpenStringEnumTest<GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope> {

    GitHubPullRequestReviewCommentCopilotCodeReviewSourceScopeTest() {
        super(
                GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope.class,
                GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope::of,
                GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope::value,
                "unknown-value",
                GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope.UNRECOGNIZED);
    }
}
