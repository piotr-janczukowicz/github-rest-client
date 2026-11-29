package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestMergeAsyncActionTest extends AbstractOpenStringEnumTest<GitHubPullRequestMergeAsyncAction> {

    GitHubPullRequestMergeAsyncActionTest() {
        super(
                GitHubPullRequestMergeAsyncAction.class,
                GitHubPullRequestMergeAsyncAction::of,
                GitHubPullRequestMergeAsyncAction::value,
                "unknown-value",
                GitHubPullRequestMergeAsyncAction.UNRECOGNIZED);
    }
}
