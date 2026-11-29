package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodingAgentPolicyStateTest extends AbstractClosedStringEnumTest<GitHubCodingAgentPolicyState> {

    GitHubCodingAgentPolicyStateTest() {
        super(
                GitHubCodingAgentPolicyState.class,
                GitHubCodingAgentPolicyState::of,
                GitHubCodingAgentPolicyState::value,
                "unknown-value");
    }
}
