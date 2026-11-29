package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubHostedRunnerStatusTest extends AbstractOpenStringEnumTest<GitHubHostedRunnerStatus> {

    GitHubHostedRunnerStatusTest() {
        super(
                GitHubHostedRunnerStatus.class,
                GitHubHostedRunnerStatus::of,
                GitHubHostedRunnerStatus::value,
                "unknown-value",
                GitHubHostedRunnerStatus.UNRECOGNIZED);
    }
}
