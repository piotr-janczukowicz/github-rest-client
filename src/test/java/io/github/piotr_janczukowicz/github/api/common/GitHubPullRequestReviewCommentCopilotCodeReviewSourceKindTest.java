package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewCommentCopilotCodeReviewSourceKindTest
        extends AbstractOpenStringEnumTest<GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind> {

    GitHubPullRequestReviewCommentCopilotCodeReviewSourceKindTest() {
        super(
                GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind.class,
                GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind::of,
                GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind::value,
                "unknown-value",
                GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind.UNRECOGNIZED);
    }
}
