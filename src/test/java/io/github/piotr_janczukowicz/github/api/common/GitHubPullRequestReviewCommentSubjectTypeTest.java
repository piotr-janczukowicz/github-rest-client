package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewCommentSubjectTypeTest
        extends AbstractOpenStringEnumTest<GitHubPullRequestReviewCommentSubjectType> {

    GitHubPullRequestReviewCommentSubjectTypeTest() {
        super(
                GitHubPullRequestReviewCommentSubjectType.class,
                GitHubPullRequestReviewCommentSubjectType::of,
                GitHubPullRequestReviewCommentSubjectType::value,
                "unknown-value",
                GitHubPullRequestReviewCommentSubjectType.UNRECOGNIZED);
    }
}
