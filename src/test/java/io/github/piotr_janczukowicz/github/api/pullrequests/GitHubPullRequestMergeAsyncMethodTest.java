package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestMergeAsyncMethodTest extends AbstractOpenStringEnumTest<GitHubPullRequestMergeAsyncMethod> {

    GitHubPullRequestMergeAsyncMethodTest() {
        super(
                GitHubPullRequestMergeAsyncMethod.class,
                GitHubPullRequestMergeAsyncMethod::of,
                GitHubPullRequestMergeAsyncMethod::value,
                "unknown-value",
                GitHubPullRequestMergeAsyncMethod.UNRECOGNIZED);
    }
}
