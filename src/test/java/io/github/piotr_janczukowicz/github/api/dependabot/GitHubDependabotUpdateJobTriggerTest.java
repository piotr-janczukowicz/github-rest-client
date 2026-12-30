package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotUpdateJobTriggerTest extends AbstractOpenStringEnumTest<GitHubDependabotUpdateJobTrigger> {

    GitHubDependabotUpdateJobTriggerTest() {
        super(
                GitHubDependabotUpdateJobTrigger.class,
                GitHubDependabotUpdateJobTrigger::of,
                GitHubDependabotUpdateJobTrigger::value,
                "unknown-value",
                GitHubDependabotUpdateJobTrigger.UNRECOGNIZED);
    }
}
