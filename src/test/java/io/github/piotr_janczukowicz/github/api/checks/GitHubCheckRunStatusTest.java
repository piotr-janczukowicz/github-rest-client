package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCheckRunStatusTest extends AbstractOpenStringEnumTest<GitHubCheckRunStatus> {

    GitHubCheckRunStatusTest() {
        super(
                GitHubCheckRunStatus.class,
                GitHubCheckRunStatus::of,
                GitHubCheckRunStatus::value,
                "unknown-value",
                GitHubCheckRunStatus.UNRECOGNIZED);
    }
}
