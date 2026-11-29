package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPullRequestsSortTest extends AbstractClosedStringEnumTest<GitHubListPullRequestsSort> {

    GitHubListPullRequestsSortTest() {
        super(
                GitHubListPullRequestsSort.class,
                GitHubListPullRequestsSort::of,
                GitHubListPullRequestsSort::value,
                "unknown-value");
    }
}
