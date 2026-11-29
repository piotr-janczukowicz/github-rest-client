package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewPolicyManagedByTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewPolicyManagedBy> {

    GitHubOrganizationCopilotCodeReviewPolicyManagedByTest() {
        super(
                GitHubOrganizationCopilotCodeReviewPolicyManagedBy.class,
                GitHubOrganizationCopilotCodeReviewPolicyManagedBy::of,
                GitHubOrganizationCopilotCodeReviewPolicyManagedBy::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewPolicyManagedBy.UNRECOGNIZED);
    }
}
