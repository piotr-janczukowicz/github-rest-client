package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAutomationPullRequestReviewSubmittedStateInputTest
        extends AbstractClosedStringEnumTest<GitHubAutomationPullRequestReviewSubmittedStateInput> {

    GitHubAutomationPullRequestReviewSubmittedStateInputTest() {
        super(
                GitHubAutomationPullRequestReviewSubmittedStateInput.class,
                GitHubAutomationPullRequestReviewSubmittedStateInput::of,
                GitHubAutomationPullRequestReviewSubmittedStateInput::value,
                "unknown-value");
    }
}
