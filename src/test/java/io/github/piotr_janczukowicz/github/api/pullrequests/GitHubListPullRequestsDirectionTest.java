package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPullRequestsDirectionTest extends AbstractClosedStringEnumTest<GitHubListPullRequestsDirection> {

    GitHubListPullRequestsDirectionTest() {
        super(
                GitHubListPullRequestsDirection.class,
                GitHubListPullRequestsDirection::of,
                GitHubListPullRequestsDirection::value,
                "unknown-value");
    }
}
