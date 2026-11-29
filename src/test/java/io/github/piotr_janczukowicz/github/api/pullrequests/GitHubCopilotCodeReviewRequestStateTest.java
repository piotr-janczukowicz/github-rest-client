package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotCodeReviewRequestStateTest extends AbstractOpenStringEnumTest<GitHubCopilotCodeReviewRequestState> {

    GitHubCopilotCodeReviewRequestStateTest() {
        super(
                GitHubCopilotCodeReviewRequestState.class,
                GitHubCopilotCodeReviewRequestState::of,
                GitHubCopilotCodeReviewRequestState::value,
                "unknown-value",
                GitHubCopilotCodeReviewRequestState.UNRECOGNIZED);
    }
}
