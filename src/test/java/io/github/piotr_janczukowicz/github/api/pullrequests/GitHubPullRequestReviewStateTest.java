package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestReviewStateTest extends AbstractOpenStringEnumTest<GitHubPullRequestReviewState> {

    GitHubPullRequestReviewStateTest() {
        super(
                GitHubPullRequestReviewState.class,
                GitHubPullRequestReviewState::of,
                GitHubPullRequestReviewState::value,
                "unknown-value",
                GitHubPullRequestReviewState.UNRECOGNIZED);
    }
}
