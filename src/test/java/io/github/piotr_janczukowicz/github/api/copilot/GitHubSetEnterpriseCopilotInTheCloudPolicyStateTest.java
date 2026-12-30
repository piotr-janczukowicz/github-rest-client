package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSetEnterpriseCopilotInTheCloudPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubSetEnterpriseCopilotInTheCloudPolicyState> {

    GitHubSetEnterpriseCopilotInTheCloudPolicyStateTest() {
        super(
                GitHubSetEnterpriseCopilotInTheCloudPolicyState.class,
                GitHubSetEnterpriseCopilotInTheCloudPolicyState::of,
                GitHubSetEnterpriseCopilotInTheCloudPolicyState::value,
                "unknown-value");
    }
}
