package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubReviewCommentCopilotCodeReviewSourceKindTest
        extends AbstractOpenStringEnumTest<GitHubReviewCommentCopilotCodeReviewSourceKind> {

    GitHubReviewCommentCopilotCodeReviewSourceKindTest() {
        super(
                GitHubReviewCommentCopilotCodeReviewSourceKind.class,
                GitHubReviewCommentCopilotCodeReviewSourceKind::of,
                GitHubReviewCommentCopilotCodeReviewSourceKind::value,
                "unknown-value",
                GitHubReviewCommentCopilotCodeReviewSourceKind.UNRECOGNIZED);
    }
}
