package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCheckRunQueryStatusTest extends AbstractClosedStringEnumTest<GitHubCheckRunQueryStatus> {

    GitHubCheckRunQueryStatusTest() {
        super(
                GitHubCheckRunQueryStatus.class,
                GitHubCheckRunQueryStatus::of,
                GitHubCheckRunQueryStatus::value,
                "unknown-value");
    }
}
