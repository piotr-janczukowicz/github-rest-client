package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotSeatPlanTypeTest extends AbstractOpenStringEnumTest<GitHubCopilotSeatPlanType> {

    GitHubCopilotSeatPlanTypeTest() {
        super(
                GitHubCopilotSeatPlanType.class,
                GitHubCopilotSeatPlanType::of,
                GitHubCopilotSeatPlanType::value,
                "unknown-value",
                GitHubCopilotSeatPlanType.UNRECOGNIZED);
    }
}
