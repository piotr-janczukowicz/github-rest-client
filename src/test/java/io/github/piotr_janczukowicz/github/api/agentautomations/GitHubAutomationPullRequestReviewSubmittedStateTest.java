package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationPullRequestReviewSubmittedStateTest
        extends AbstractOpenStringEnumTest<GitHubAutomationPullRequestReviewSubmittedState> {

    GitHubAutomationPullRequestReviewSubmittedStateTest() {
        super(
                GitHubAutomationPullRequestReviewSubmittedState.class,
                GitHubAutomationPullRequestReviewSubmittedState::of,
                GitHubAutomationPullRequestReviewSubmittedState::value,
                "unknown-value",
                GitHubAutomationPullRequestReviewSubmittedState.UNRECOGNIZED);
    }
}
