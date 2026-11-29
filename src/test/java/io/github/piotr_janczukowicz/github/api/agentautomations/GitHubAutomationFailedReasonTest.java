package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationFailedReasonTest extends AbstractOpenStringEnumTest<GitHubAutomationFailedReason> {

    GitHubAutomationFailedReasonTest() {
        super(
                GitHubAutomationFailedReason.class,
                GitHubAutomationFailedReason::of,
                GitHubAutomationFailedReason::value,
                "unknown-value",
                GitHubAutomationFailedReason.UNRECOGNIZED);
    }
}
