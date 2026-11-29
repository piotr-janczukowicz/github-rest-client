package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewPolicyConfiguredStateTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewPolicyConfiguredState> {

    GitHubOrganizationCopilotCodeReviewPolicyConfiguredStateTest() {
        super(
                GitHubOrganizationCopilotCodeReviewPolicyConfiguredState.class,
                GitHubOrganizationCopilotCodeReviewPolicyConfiguredState::of,
                GitHubOrganizationCopilotCodeReviewPolicyConfiguredState::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewPolicyConfiguredState.UNRECOGNIZED);
    }
}
