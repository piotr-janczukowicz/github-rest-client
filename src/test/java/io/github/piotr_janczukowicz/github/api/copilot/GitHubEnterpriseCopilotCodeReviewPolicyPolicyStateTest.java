package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseCopilotCodeReviewPolicyPolicyStateTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseCopilotCodeReviewPolicyPolicyState> {

    GitHubEnterpriseCopilotCodeReviewPolicyPolicyStateTest() {
        super(
                GitHubEnterpriseCopilotCodeReviewPolicyPolicyState.class,
                GitHubEnterpriseCopilotCodeReviewPolicyPolicyState::of,
                GitHubEnterpriseCopilotCodeReviewPolicyPolicyState::value,
                "unknown-value",
                GitHubEnterpriseCopilotCodeReviewPolicyPolicyState.UNRECOGNIZED);
    }
}
