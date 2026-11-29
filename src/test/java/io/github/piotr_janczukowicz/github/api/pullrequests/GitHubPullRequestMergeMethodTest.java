package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPullRequestMergeMethodTest extends AbstractClosedStringEnumTest<GitHubPullRequestMergeMethod> {

    GitHubPullRequestMergeMethodTest() {
        super(
                GitHubPullRequestMergeMethod.class,
                GitHubPullRequestMergeMethod::of,
                GitHubPullRequestMergeMethod::value,
                "unknown-value");
    }
}
