package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotOrganizationPlanTypeTest extends AbstractOpenStringEnumTest<GitHubCopilotOrganizationPlanType> {

    GitHubCopilotOrganizationPlanTypeTest() {
        super(
                GitHubCopilotOrganizationPlanType.class,
                GitHubCopilotOrganizationPlanType::of,
                GitHubCopilotOrganizationPlanType::value,
                "unknown-value",
                GitHubCopilotOrganizationPlanType.UNRECOGNIZED);
    }
}
