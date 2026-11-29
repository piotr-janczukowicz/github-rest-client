package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedByTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy> {

    GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedByTest() {
        super(
                GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy.class,
                GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy::of,
                GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy.UNRECOGNIZED);
    }
}
