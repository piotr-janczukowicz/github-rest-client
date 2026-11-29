package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewRunnerRunnerTypeTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewRunnerRunnerType> {

    GitHubOrganizationCopilotCodeReviewRunnerRunnerTypeTest() {
        super(
                GitHubOrganizationCopilotCodeReviewRunnerRunnerType.class,
                GitHubOrganizationCopilotCodeReviewRunnerRunnerType::of,
                GitHubOrganizationCopilotCodeReviewRunnerRunnerType::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewRunnerRunnerType.UNRECOGNIZED);
    }
}
