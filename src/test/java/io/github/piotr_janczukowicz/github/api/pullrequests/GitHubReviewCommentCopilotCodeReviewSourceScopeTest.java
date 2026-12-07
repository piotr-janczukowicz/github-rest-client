package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubReviewCommentCopilotCodeReviewSourceScopeTest
        extends AbstractOpenStringEnumTest<GitHubReviewCommentCopilotCodeReviewSourceScope> {

    GitHubReviewCommentCopilotCodeReviewSourceScopeTest() {
        super(
                GitHubReviewCommentCopilotCodeReviewSourceScope.class,
                GitHubReviewCommentCopilotCodeReviewSourceScope::of,
                GitHubReviewCommentCopilotCodeReviewSourceScope::value,
                "unknown-value",
                GitHubReviewCommentCopilotCodeReviewSourceScope.UNRECOGNIZED);
    }
}
