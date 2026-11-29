package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewPolicyEffectiveStateTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewPolicyEffectiveState> {

    GitHubOrganizationCopilotCodeReviewPolicyEffectiveStateTest() {
        super(
                GitHubOrganizationCopilotCodeReviewPolicyEffectiveState.class,
                GitHubOrganizationCopilotCodeReviewPolicyEffectiveState::of,
                GitHubOrganizationCopilotCodeReviewPolicyEffectiveState::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewPolicyEffectiveState.UNRECOGNIZED);
    }
}
