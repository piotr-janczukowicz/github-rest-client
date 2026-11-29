package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewCommentSideTest extends AbstractOpenStringEnumTest<GitHubPullRequestReviewCommentSide> {

    GitHubPullRequestReviewCommentSideTest() {
        super(
                GitHubPullRequestReviewCommentSide.class,
                GitHubPullRequestReviewCommentSide::of,
                GitHubPullRequestReviewCommentSide::value,
                "unknown-value",
                GitHubPullRequestReviewCommentSide.UNRECOGNIZED);
    }
}
