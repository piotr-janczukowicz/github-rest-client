package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateCheckRunStatusTest extends AbstractClosedStringEnumTest<GitHubCreateCheckRunStatus> {

    GitHubCreateCheckRunStatusTest() {
        super(
                GitHubCreateCheckRunStatus.class,
                GitHubCreateCheckRunStatus::of,
                GitHubCreateCheckRunStatus::value,
                "unknown-value");
    }
}
