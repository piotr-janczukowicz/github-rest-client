package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotCodingAgentEnabledRepositoriesTest
        extends AbstractOpenStringEnumTest<GitHubCopilotCodingAgentEnabledRepositories> {

    GitHubCopilotCodingAgentEnabledRepositoriesTest() {
        super(
                GitHubCopilotCodingAgentEnabledRepositories.class,
                GitHubCopilotCodingAgentEnabledRepositories::of,
                GitHubCopilotCodingAgentEnabledRepositories::value,
                "unknown-value",
                GitHubCopilotCodingAgentEnabledRepositories.UNRECOGNIZED);
    }
}
