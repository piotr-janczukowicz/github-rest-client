package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewCommentEventCommentUserTypeTest
        extends AbstractOpenStringEnumTest<GitHubPullRequestReviewCommentEventCommentUserType> {

    GitHubPullRequestReviewCommentEventCommentUserTypeTest() {
        super(
                GitHubPullRequestReviewCommentEventCommentUserType.class,
                GitHubPullRequestReviewCommentEventCommentUserType::of,
                GitHubPullRequestReviewCommentEventCommentUserType::value,
                "unknown-value",
                GitHubPullRequestReviewCommentEventCommentUserType.UNRECOGNIZED);
    }
}
