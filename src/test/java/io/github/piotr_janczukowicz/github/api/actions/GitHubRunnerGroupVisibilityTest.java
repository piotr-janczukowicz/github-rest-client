package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRunnerGroupVisibilityTest extends AbstractClosedStringEnumTest<GitHubRunnerGroupVisibility> {

    GitHubRunnerGroupVisibilityTest() {
        super(
                GitHubRunnerGroupVisibility.class,
                GitHubRunnerGroupVisibility::of,
                GitHubRunnerGroupVisibility::value,
                "unknown-value");
    }
}
