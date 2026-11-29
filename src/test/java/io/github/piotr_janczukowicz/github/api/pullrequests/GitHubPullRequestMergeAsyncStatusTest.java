package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestMergeAsyncStatusTest extends AbstractOpenStringEnumTest<GitHubPullRequestMergeAsyncStatus> {

    GitHubPullRequestMergeAsyncStatusTest() {
        super(
                GitHubPullRequestMergeAsyncStatus.class,
                GitHubPullRequestMergeAsyncStatus::of,
                GitHubPullRequestMergeAsyncStatus::value,
                "unknown-value",
                GitHubPullRequestMergeAsyncStatus.UNRECOGNIZED);
    }
}
