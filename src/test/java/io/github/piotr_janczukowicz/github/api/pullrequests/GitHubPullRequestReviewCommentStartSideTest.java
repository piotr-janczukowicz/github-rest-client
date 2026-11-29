package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPullRequestReviewCommentStartSideTest
        extends AbstractClosedStringEnumTest<GitHubPullRequestReviewCommentStartSide> {

    GitHubPullRequestReviewCommentStartSideTest() {
        super(
                GitHubPullRequestReviewCommentStartSide.class,
                GitHubPullRequestReviewCommentStartSide::of,
                GitHubPullRequestReviewCommentStartSide::value,
                "unknown-value");
    }
}
