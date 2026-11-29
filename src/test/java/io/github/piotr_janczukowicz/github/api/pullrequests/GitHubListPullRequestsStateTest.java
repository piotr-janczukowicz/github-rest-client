package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPullRequestsStateTest extends AbstractClosedStringEnumTest<GitHubListPullRequestsState> {

    GitHubListPullRequestsStateTest() {
        super(
                GitHubListPullRequestsState.class,
                GitHubListPullRequestsState::of,
                GitHubListPullRequestsState::value,
                "unknown-value");
    }
}
