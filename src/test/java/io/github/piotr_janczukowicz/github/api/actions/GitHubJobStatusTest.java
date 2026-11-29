package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubJobStatusTest extends AbstractOpenStringEnumTest<GitHubJobStatus> {

    GitHubJobStatusTest() {
        super(
                GitHubJobStatus.class,
                GitHubJobStatus::of,
                GitHubJobStatus::value,
                "unknown-value",
                GitHubJobStatus.UNRECOGNIZED);
    }
}
