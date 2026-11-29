package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCheckRunFilterModeTest extends AbstractClosedStringEnumTest<GitHubCheckRunFilterMode> {

    GitHubCheckRunFilterModeTest() {
        super(
                GitHubCheckRunFilterMode.class,
                GitHubCheckRunFilterMode::of,
                GitHubCheckRunFilterMode::value,
                "unknown-value");
    }
}
