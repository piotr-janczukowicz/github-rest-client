package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateCheckRunStatusTest extends AbstractClosedStringEnumTest<GitHubUpdateCheckRunStatus> {

    GitHubUpdateCheckRunStatusTest() {
        super(
                GitHubUpdateCheckRunStatus.class,
                GitHubUpdateCheckRunStatus::of,
                GitHubUpdateCheckRunStatus::value,
                "unknown-value");
    }
}
