package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotUpdateJobStatusTest extends AbstractOpenStringEnumTest<GitHubDependabotUpdateJobStatus> {

    GitHubDependabotUpdateJobStatusTest() {
        super(
                GitHubDependabotUpdateJobStatus.class,
                GitHubDependabotUpdateJobStatus::of,
                GitHubDependabotUpdateJobStatus::value,
                "unknown-value",
                GitHubDependabotUpdateJobStatus.UNRECOGNIZED);
    }
}
