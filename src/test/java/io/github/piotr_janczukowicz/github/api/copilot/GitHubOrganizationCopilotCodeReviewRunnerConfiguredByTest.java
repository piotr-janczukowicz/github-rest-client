package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewRunnerConfiguredByTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy> {

    GitHubOrganizationCopilotCodeReviewRunnerConfiguredByTest() {
        super(
                GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy.class,
                GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy::of,
                GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy.UNRECOGNIZED);
    }
}
