package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPullRequestsOnAlertsStateTest extends AbstractOpenStringEnumTest<GitHubPullRequestsOnAlertsState> {

    GitHubPullRequestsOnAlertsStateTest() {
        super(
                GitHubPullRequestsOnAlertsState.class,
                GitHubPullRequestsOnAlertsState::of,
                GitHubPullRequestsOnAlertsState::value,
                "unknown-value",
                GitHubPullRequestsOnAlertsState.UNRECOGNIZED);
    }
}
