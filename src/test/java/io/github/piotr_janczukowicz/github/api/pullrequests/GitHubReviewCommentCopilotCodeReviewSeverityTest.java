package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubReviewCommentCopilotCodeReviewSeverityTest
        extends AbstractOpenStringEnumTest<GitHubReviewCommentCopilotCodeReviewSeverity> {

    GitHubReviewCommentCopilotCodeReviewSeverityTest() {
        super(
                GitHubReviewCommentCopilotCodeReviewSeverity.class,
                GitHubReviewCommentCopilotCodeReviewSeverity::of,
                GitHubReviewCommentCopilotCodeReviewSeverity::value,
                "unknown-value",
                GitHubReviewCommentCopilotCodeReviewSeverity.UNRECOGNIZED);
    }
}
