package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewCommentCopilotCodeReviewSeverityTest
        extends AbstractOpenStringEnumTest<GitHubPullRequestReviewCommentCopilotCodeReviewSeverity> {

    GitHubPullRequestReviewCommentCopilotCodeReviewSeverityTest() {
        super(
                GitHubPullRequestReviewCommentCopilotCodeReviewSeverity.class,
                GitHubPullRequestReviewCommentCopilotCodeReviewSeverity::of,
                GitHubPullRequestReviewCommentCopilotCodeReviewSeverity::value,
                "unknown-value",
                GitHubPullRequestReviewCommentCopilotCodeReviewSeverity.UNRECOGNIZED);
    }
}
