package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubJobStepStatusTest extends AbstractOpenStringEnumTest<GitHubJobStepStatus> {

    GitHubJobStepStatusTest() {
        super(
                GitHubJobStepStatus.class,
                GitHubJobStepStatus::of,
                GitHubJobStepStatus::value,
                "unknown-value",
                GitHubJobStepStatus.UNRECOGNIZED);
    }
}
